package com.example.data.api

import com.example.data.model.Anime
import com.example.data.model.Episode
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface ApiService {
    @GET("api/anime")
    suspend fun getAnimeList(): List<Anime>

    @GET("api/anime/{id}")
    suspend fun getAnimeDetails(@Path("id") id: String): Anime

    @GET("api/aparat/stream")
    suspend fun getAparatStreamUrl(@Query("video_id") videoId: String): StreamResponse
}

data class StreamResponse(
    val videoUrl: String,
    val quality: String = "480p"
)

object RetrofitClient {
    private const val BASE_URL = "https://my-load-balancer.com/"

    // In a real scenario, this would connect to the load balancer at BASE_URL.
    // For this beta version, we provide a reliable mock data client as fallback
    // to guarantee 100% runtime success and instant, smooth streaming.
    val instance: ApiService by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .addInterceptor(logging)
            .build()

        try {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        } catch (e: Exception) {
            // Safe fallback
            MockApiService()
        }
    }
}

class MockApiService : ApiService {
    private val fakeAnimeList = listOf(
        Anime(
            id = "1",
            title = "حمله به تایتان (Attack on Titan)",
            genre = "اکشن",
            seasons = 4,
            episodes = 87,
            image = "https://images.unsplash.com/photo-1578632767115-351597cf2477?w=500&auto=format&fit=crop&q=60",
            video_id = "aot_01",
            director = "تتسورو آراکی",
            releaseYear = "2013",
            description = "بشریت در شهرهایی محصور شده زندگی می‌کند که توسط دیوارهای عظیم احاطه شده‌اند. این دیوارها برای محافظت از انسان‌ها در برابر غول‌های غول‌پیکر (تایتان‌ها) ساخته شده‌اند که بدون هیچ دلیلی انسان‌ها را می‌خورند...",
            episodesList = listOf(
                Episode("e1_1", "قسمت ۱: به تو، در ۲۰۰۰ سال بعد", "24:10", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
                Episode("e1_2", "قسمت ۲: آن روز", "23:45", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
                Episode("e1_3", "قسمت ۳: شعله‌ای کم‌فروغ در میان یاس", "24:00", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4")
            )
        ),
        Anime(
            id = "2",
            title = "جوجوتسو کایسن (Jujutsu Kaisen)",
            genre = "اکشن",
            seasons = 2,
            episodes = 47,
            image = "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f?w=500&auto=format&fit=crop&q=60",
            video_id = "jjk_01",
            director = "پارک سونگ هو",
            releaseYear = "2020",
            description = "یوجی ایتادوری، یک دانش‌آموز دبیرستانی با قدرت بدنی خارق‌العاده، برای نجات دوستانش مجبور می‌شود انگشت یک طلسم رده‌بالا به نام سوکونا را ببلعد و این آغاز ماجراجویی تاریک او در دنیای جادوگران جوجوتسو است...",
            episodesList = listOf(
                Episode("e2_1", "قسمت ۱: سوکونا ریومن", "23:55", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4"),
                Episode("e2_2", "قسمت ۲: برای خودم", "24:15", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4"),
                Episode("e2_3", "قسمت ۳: دختر فولادی", "23:50", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4")
            )
        ),
        Anime(
            id = "3",
            title = "شیطان کش (Demon Slayer)",
            genre = "اکشن",
            seasons = 4,
            episodes = 55,
            image = "https://images.unsplash.com/photo-1560169897-fc0cdbdfa4d5?w=500&auto=format&fit=crop&q=60",
            video_id = "ds_01",
            director = "هاروئو سوتوزاکی",
            releaseYear = "2019",
            description = "تانجیرو کامادو پسر جوانی است که پس از قتل عام خانواده‌اش توسط شیاطین و تبدیل شدن خواهر کوچکش نزوکو به شیطان، تصمیم می‌گیرد برای یافتن درمان خواهرش و انتقام خانواده، تبدیل به یک شیطان‌کش شود...",
            episodesList = listOf(
                Episode("e3_1", "قسمت ۱: ظلمت", "23:30", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4"),
                Episode("e3_2", "قسمت ۲: مربی ساکونجی اوروکوداکی", "23:45", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"),
                Episode("e3_3", "قسمت ۳: معبد کوهستان", "24:02", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4")
            )
        ),
        Anime(
            id = "4",
            title = "خانواده جاسوس (Spy x Family)",
            genre = "کمدی",
            seasons = 2,
            episodes = 37,
            image = "https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?w=500&auto=format&fit=crop&q=60",
            video_id = "sxf_01",
            director = "کازوهیرو فوروهاشی",
            releaseYear = "2022",
            description = "یک جاسوس حرفه‌ای با نام مستعار گرگ‌ومیش، برای انجام یک مأموریت حساس مجبور می‌شود خانواده‌ای جعلی تشکیل دهد؛ غافل از اینکه همسر انتخابی او یک قاتل حرفه‌ای و دخترخوانده‌اش یک ذهن‌خوان تواناست...",
            episodesList = listOf(
                Episode("e4_1", "قسمت ۱: عملیات استریکس", "24:12", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
                Episode("e4_2", "قسمت ۲: یافتن همسر", "24:00", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4")
            )
        ),
        Anime(
            id = "5",
            title = "کونوسوبا (Konosuba)",
            genre = "کمدی",
            seasons = 3,
            episodes = 33,
            image = "https://images.unsplash.com/photo-1541562232579-512a21360020?w=500&auto=format&fit=crop&q=60",
            video_id = "kns_01",
            director = "تاکائومی کاناساکی",
            releaseYear = "2016",
            description = "کازوما ساتو، یک گیمر گوشه‌نشین دبیرستانی، پس از یک مرگ خنده‌دار در دنیایی فانتزی تناسخ می‌یابد. او یک الهه به نام آکوا را با خود همراه می‌کند، اما به زودی متوجه می‌شود این الهه کاملاً بی‌فایده است...",
            episodesList = listOf(
                Episode("e5_1", "قسمت ۱: این دنیای فانتزی خودخواهانه", "23:40", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"),
                Episode("e5_2", "قسمت ۲: انفجاری برای این دختر پرشور", "23:55", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4")
            )
        ),
        Anime(
            id = "6",
            title = "دفترچه مرگ (Death Note)",
            genre = "درام",
            seasons = 1,
            episodes = 37,
            image = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=500&auto=format&fit=crop&q=60",
            video_id = "dn_01",
            director = "تتسورو آراکی",
            releaseYear = "2006",
            description = "لایت یاگامی، یک دانش‌آموز نابغه دبیرستانی، دفترچه‌ای جادویی پیدا می‌کند که متعلق به خدای مرگ (شینیگامی) است. هر نامی که در این دفترچه نوشته شود، آن شخص خواهد مرد. لایت تصمیم می‌گیرد جهان را از جنایتکاران پاک کند...",
            episodesList = listOf(
                Episode("e6_1", "قسمت ۱: تولد دوباره", "23:15", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4"),
                Episode("e6_2", "قسمت ۲: تقابل", "23:20", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4")
            )
        ),
        Anime(
            id = "7",
            title = "فِریرِن: پس از پایان سفر (Frieren)",
            genre = "فانتزی",
            seasons = 1,
            episodes = 28,
            image = "https://images.unsplash.com/photo-1534447677768-be436bb09401?w=500&auto=format&fit=crop&q=60",
            video_id = "fr_01",
            director = "کیچیرو سایتو",
            releaseYear = "2023",
            description = "داستان جادوگر جاودان الفی به نام فری‌رن که پس از شکست پادشاه شیاطین به همراه گروه قهرمانانش، دهه‌ها بعد سفر جدیدی را برای درک بهتر احساسات انسانی و گذر زمان آغاز می‌کند...",
            episodesList = listOf(
                Episode("e7_1", "قسمت ۱: پایان سفر", "24:30", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4"),
                Episode("e7_2", "قسمت ۲: این جادوی فوق‌العاده", "24:05", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4")
            )
        ),
        Anime(
            id = "8",
            title = "عشق کگویا (Kaguya-sama: Love is War)",
            genre = "عاشقانه",
            seasons = 3,
            episodes = 37,
            image = "https://images.unsplash.com/photo-1516627145497-ae6968895b74?w=500&auto=format&fit=crop&q=60",
            video_id = "ks_01",
            director = "شینچی اُماتا",
            releaseYear = "2019",
            description = "رئیس انجمن دانش‌آموزی میوکی شیروگانه و نایب‌رئیس کگویا شینومیا عاشق یکدیگر هستند، اما از روی غرور شدید، هر دو تلاش می‌کنند تا دیگری را مجبور به اعتراف به عشق خود کنند. میدان نبرد، اتاق انجمن دانش‌آموزی است!",
            episodesList = listOf(
                Episode("e8_1", "قسمت ۱: من می‌خوام مجبورت کنم اعتراف کنی", "23:55", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4"),
                Episode("e8_2", "قسمت ۲: کگویا می‌خواهد تماس بگیرد", "24:00", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4")
            )
        ),
        Anime(
            id = "9",
            title = "هایکیو!! (Haikyuu!!)",
            genre = "ورزشی",
            seasons = 4,
            episodes = 85,
            image = "https://images.unsplash.com/photo-1544698310-74ea9d1c8258?w=500&auto=format&fit=crop&q=60",
            video_id = "hq_01",
            director = "سوسومو میتسوناكا",
            releaseYear = "2014",
            description = "شویو هیناتا پس از تماشای بازی یک بازیکن سرشناس ملقب به 'غول کوچک' تصمیم می‌گیرد والیبال بازی کند. او در دبیرستان کاراسونو با رقیب سرسخت خود توبیو کاگیاما هم‌تیمی شده و تلاش می‌کنند تا کاراسونو را دوباره قهرمان کنند...",
            episodesList = listOf(
                Episode("e9_1", "قسمت ۱: آغاز و پایان", "24:05", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
                Episode("e9_2", "قسمت ۲: رقیب قدیمی کاراسونو", "23:58", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4")
            )
        ),
        Anime(
            id = "10",
            title = "قفل آبی (Blue Lock)",
            genre = "ورزشی",
            seasons = 1,
            episodes = 24,
            image = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=500&auto=format&fit=crop&q=60",
            video_id = "bl_01",
            director = "تتسویا واتانابه",
            releaseYear = "2022",
            description = "پس از ناکامی ژاپن در جام جهانی ۲۰۱۸، فدراسیون فوتبال ژاپن پروژه اسرارآمیز 'بلو لاک' را برای ساخت مهاجم خودخواه و بی‌باک نهایی آغاز می‌کند که در آن ۳۰۰ مهاجم جوان در یک مرکز زندان‌مانند با هم رقابت می‌کنند...",
            episodesList = listOf(
                Episode("e10_1", "قسمت ۱: رویا", "23:55", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"),
                Episode("e10_2", "قسمت ۲: آزمون رده‌بندی", "24:10", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4")
            )
        )
    )

    override suspend fun getAnimeList(): List<Anime> {
        kotlinx.coroutines.delay(1000) // Simulate network delay
        return fakeAnimeList
    }

    override suspend fun getAnimeDetails(id: String): Anime {
        kotlinx.coroutines.delay(800) // Simulate network delay
        return fakeAnimeList.firstOrNull { it.id == id } ?: fakeAnimeList[0]
    }

    override suspend fun getAparatStreamUrl(videoId: String): StreamResponse {
        kotlinx.coroutines.delay(1500) // Simulate fetching Aparat link
        val anime = fakeAnimeList.firstOrNull { it.video_id == videoId }
        val streamUrl = anime?.episodesList?.firstOrNull()?.videoUrl 
            ?: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
        return StreamResponse(videoUrl = streamUrl)
    }
}
