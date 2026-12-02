//package com.example.gestortareasv3_zeiwargar.vistas
//
//val supabase = createSupabaseClient(
//    supabaseUrl = "https://bpdndonhjiysxlpjbtcc.supabase.co",
//    supabaseKey = "sb_publishable_9msJK9NlSLa_Cm8NgV6b-w_ZDlutFXZ"
//) {
//    install(Postgrest)
//}
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            MaterialTheme {
//                // A surface container using the 'background' color from the theme
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    TodoList()
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun TodoList() {
//    var items by remember { mutableStateOf<List<TodoItem>>(listOf()) }
//    LaunchedEffect(Unit) {
//        withContext(Dispatchers.IO) {
//            items = supabase.from("todos")
//                .select().decodeList<TodoItem>()
//        }
//    }
//    LazyColumn {
//        items(
//            items,
//            key = { item -> item.id },
//        ) { item ->
//            Text(
//                item.name,
//                modifier = Modifier.padding(8.dp),
//            )
//        }
//    }
//}