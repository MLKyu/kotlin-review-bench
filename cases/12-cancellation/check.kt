import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun check() {
    val poller = Poller(5) { delay(60_000); null }
    runBlocking {
        val job = launch(Dispatchers.Default) { poller.poll() }
        delay(50)
        job.cancel()
        job.join()
    }
    eq(0, poller.failures)
}
