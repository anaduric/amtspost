package com.example.amtspost.data.local

import com.example.amtspost.data.local.model.dao.Analysis
import com.example.amtspost.data.local.model.dao.Deadline
import com.example.amtspost.data.local.model.dao.Letter
import com.example.amtspost.data.local.model.dao.Todo
import com.example.amtspost.data.local.model.schema.Analyses
import com.example.amtspost.data.local.model.schema.Deadlines
import com.example.amtspost.data.local.model.schema.Letters
import com.example.amtspost.data.local.model.schema.Todos
import com.example.amtspost.data.remote.CurrentSession
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.number
import org.jetbrains.exposed.v1.core.DatabaseConfig
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import java.io.File

class LetterLocalDataSource(filesDir: File) : LetterAPI {
    private val db by lazy {
        Database.connect(
            url = "jdbc:h2:$filesDir/db",
            driver = "org.h2.Driver",
            databaseConfig = DatabaseConfig {
                keepLoadedReferencesOutOfTransaction = true
            }
        ).apply {
            transaction(this) {
                val tables = arrayOf(Letters, Analyses, Deadlines, Todos)

                SchemaUtils.create(*tables)

                if (Letter.all().empty()) {
                    val testLetter = Letter.new {
                        title = "Magistrat der Stadt Wien - MA 67 (Parkometerabgabe)"
                        userId = 42
                    }

                    val testAnalysis = Analysis.new {
                        explanation = "Du hast deine Parkgebühr (Parkpickerl/Parkschein) in Wien nicht rechtzeitig bezahlt. " +
                                "Die Stadt Wien fordert dich nun auf, die Strafe zu begleichen. Wenn du das tust, " +
                                "ist die Sache erledigt. Wenn du nicht zahlst, wird ein offizielles Verfahren gegen dich eingeleitet."
                        letter = testLetter
                    }

                    Deadline.new {
                        title = "Zahlungsfrist für die Strafverfügung (Einzahlungsfrist)"
                        dueDate = LocalDateTime(2026, 6, 15, 12, 0)
                        analysis = testAnalysis
                    }

                    Todo.new {
                        task = "Überweise den Betrag von 36,00 EUR mit der angegebenen IBAN"
                        isCompleted = false
                        analysis = testAnalysis
                    }

                    Todo.new {
                        task = "Trage den Verwendungszweck (Geschäftszahl) exakt so ein wie im Brief"
                        isCompleted = false
                        analysis = testAnalysis
                    }
                }
            }
        }
    }

    override fun <T> query(statement: () -> T): T = transaction(db) { statement() }

    override fun getAllLetters(userId: Int): List<Letter> = query {
        Letter.all().filter { it.userId == userId }
    }

    override fun saveLetter(title: String, explanation: String, deadlines: List<String>, todos: List<String>): Letter = query {
        val letter = Letter.new {
            this.title = title
            this.userId = CurrentSession.user?.id?.hashCode() ?: 0
        }
        val analysis = Analysis.new {
            this.explanation = explanation
            this.letter = letter
        }
        deadlines.forEach { d ->
            val parsedDate = extractDateFromText(d)
            Deadline.new {
                this.title = d
                this.dueDate = parsedDate
                this.analysis = analysis
            }
        }
        todos.forEach { t ->
            Todo.new {
                this.task = t
                this.isCompleted = false
                this.analysis = analysis
            }
        }
        letter
    }

    override fun deleteLetter(letter: Letter) = query {
        letter.delete()
    }

    override fun getLetterById(id: Int): Letter? = query {
        Letter.findById(id)
    }

    private fun extractDateFromText(text: String): LocalDateTime {
        return try {
            val datePattern = Regex("\\d{2}\\.\\d{2}\\.\\d{4}")
            val match = datePattern.find(text)
            if (match != null) {
                val parts = match.value.split(".")
                LocalDateTime(parts[2].toInt(), parts[1].toInt(), parts[0].toInt(), 0, 0)
            } else {
                LocalDateTime(2099, 12, 31, 0, 0)
            }
        } catch (_: Exception) {
            LocalDateTime(2099, 12, 31, 0, 0)
        }
    }

    override fun getNextDeadline(letterId: Int): String? = query {
        val letter = Letter.findById(letterId) ?: return@query null
        val analysis = letter.analysis
        val nextDeadline = analysis.deadlines
            .toList()
            .filter { it.dueDate.year != 2099 }
            .minByOrNull { it.dueDate }
        nextDeadline?.let {
            "${it.dueDate.day}.${it.dueDate.month.number}.${it.dueDate.year}"
        }
    }
}