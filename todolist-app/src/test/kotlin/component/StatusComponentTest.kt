package component

import com.yjr.component.StatusComponent
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.transactions.transaction
import kotlin.test.Test

class StatusComponentTest {
    private val statusComponent = StatusComponent()

    @Test
    fun findMaxOrder() {
        Database.connect("jdbc:sqlite:todolist.db")
        transaction{
            println("result data " +  statusComponent.findMaxOrder())
        }
    }
}