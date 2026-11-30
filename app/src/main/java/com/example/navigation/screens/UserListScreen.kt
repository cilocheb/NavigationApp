package com.example.navigation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.navigation.components.UserCard
import com.example.navigation.data.getSampleUsers
import androidx.compose.material3.ExperimentalMaterial3Api

/**
 * Экран со списком пользователей.
 *
 * @param navController Контроллер навигации для переходов.
 * @param modifier Модификатор для настройки внешнего вида.
 *
 * @author Лаврентьев Аврам Петрович
 * @since 2026-09-03
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val users = getSampleUsers()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Список пользователей") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(users) { user ->
                    UserCard(
                        user = user,
                        onClick = {
                            navController.navigate("user_detail/${user.id}")
                        }
                    )
                }
            }
        }
    }
}