package mmi.dwdi.network
/*
import mmi.dwdi.client.BuildConfig
import mmi.dwdi.client.network.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/*
 * Adds a User-Agent header to the request. The header follows this format:
 * <AppName>/<version> Dalvik/<version> (Linux; U; Android <android version>; <device ID> Build/<buildtag>)
 *
 * See user agents in mobile apps: https://www.scientiamobile.com/correctly-form-user-agents-for-mobile-apps
 * See testing user agent: https://faisalman.github.io/ua-parser-js/
 */
class UserAgentInterceptor @Inject constructor() : Interceptor {
    private val userAgent = "showcase/${BuildConfig.VERSION_NAME} ${System.getProperty("http.agent")}"

    override fun intercept(chain: Interceptor.Chain): Response = chain
        .request()
        .newBuilder()
        .header("User-Agent", userAgent)
        .build()
        .let { chain.proceed(it) }
}
*/
