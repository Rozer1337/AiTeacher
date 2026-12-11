package com.example.aiteacher.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.aiteacher.presentation.bookscreen.BookScreen
import com.example.aiteacher.presentation.chatscreen.ChatScreen
import com.example.aiteacher.presentation.mainscreen.MainScreen
import com.example.aiteacher.presentation.newbook.NewBookScreen

@Composable
fun AppNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = MainScreenRoute
    ) {
        composable<MainScreenRoute> {
            MainScreen(
                onAddBookClick = {
                    navHostController.navigate(NewBookScreenRoute)
                } ,
                onBookClick = { bookId ->
                    navHostController.navigate(BookScreenRoute(bookId))
                }
            )
        }

        composable<NewBookScreenRoute> {
            NewBookScreen()
        }

        composable<BookScreenRoute> {
            val route = it.toRoute<BookScreenRoute>()
            BookScreen(
                bookId = route.bookId,
                onAddChatClick = {navHostController.navigate(ChatScreenRoute(null, it))},
                onChatClick = { chatId, bookId ->
                    navHostController.navigate(ChatScreenRoute(chatId, bookId))
                }
                )
        }

        composable<ChatScreenRoute> {
            val route = it.toRoute<ChatScreenRoute>()
            ChatScreen(null, route.bookId)
        }
    }
}
