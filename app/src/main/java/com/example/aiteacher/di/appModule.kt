package com.example.aiteacher.di

import androidx.room3.Room
import com.example.aiteacher.database.BookDao
import com.example.aiteacher.database.BookDatabase
import com.example.aiteacher.database.ChatDao
import com.example.aiteacher.database.MessageDao
import com.example.aiteacher.domain.BookInteractor
import com.example.aiteacher.domain.ChatInteractor
import com.example.aiteacher.domain.MainInteractor
import com.example.aiteacher.domain.NewBookInteractor
import com.example.aiteacher.presentation.bookscreen.BookViewmodel
import com.example.aiteacher.presentation.chatscreen.ChatViewmodel
import com.example.aiteacher.presentation.mainscreen.MainViewmodel
import com.example.aiteacher.presentation.newbook.NewBookViewmodel
import com.example.aiteacher.repository.BookRepository
import com.example.aiteacher.repository.ChatRepository
import com.example.aiteacher.repository.MainRepository
import com.example.aiteacher.repository.NewBookRepository
import com.example.aiteacher.repository.RequestRepository
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
val appModule = module {
    single <NewBookRepository> { NewBookRepository(get()) }

    single <RequestRepository> { RequestRepository() }

    single <NewBookInteractor> { NewBookInteractor(get(), get()) }

    viewModel <NewBookViewmodel> { NewBookViewmodel(get()) }

    single <BookDatabase> { Room.databaseBuilder(androidContext(), BookDatabase::class.java, "book_database").build() }

    single <BookDao> { get <BookDatabase>().bookDao() }

    single <MainRepository> { MainRepository(get()) }

    single <MainInteractor> { MainInteractor(get()) }

    viewModel <MainViewmodel> { MainViewmodel(get()) }

    viewModel <BookViewmodel> { BookViewmodel(get(), get()) }

    single <BookRepository> { BookRepository(get(), get()) }

    single <BookInteractor> { BookInteractor(get()) }

    viewModel <ChatViewmodel> { ChatViewmodel(get(), get()) }

    single <ChatRepository> { ChatRepository(get(), get(), get()) }

    single <ChatInteractor> { ChatInteractor(get(), get()) }

    single <ChatDao> { get <BookDatabase>().chatDao() }

    single <MessageDao> { get <BookDatabase>().messageDao() }

}