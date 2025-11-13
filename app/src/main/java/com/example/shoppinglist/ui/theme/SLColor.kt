package com.example.shoppinglist.ui.theme

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color

/**
 * Базовая палитра цветов приложения.
 *
 * Назначения оттенков:
 *
 * **Light**
 * - `White` — light/surface-container-lowest, light/on-primary
 * - `Orange50` — light/surface-container-low
 * - `Red50` — light/surface-container-high
 * - `Brown50` — light/surface-container-highest
 * - `Pink50` — light/surface
 * - `Orange50_2` — light/surface-container
 * - `Orange100` — light/primary-container
 * - `Brown500` — light/primary
 * - `Orange70` — light/secondary-container
 * - `Gray900` — light/on-surface; также используется как dark/surface-container-low
 * - `Brown800` — light/on-surface-variant
 * - `Brown900` — light/on-primary-container
 * - `Brown900_2` — light/on-secondary-container
 * - `Brown600` — light/outline
 * - `Brown100_2` — light/outline-variant
 * - `Gray600` — light/outline_2 (!)
 * - `Red800` — light/error/primary
 * - `Pink100` — light/error/secondary
 * - `Green400` — light/primary/info; также dark/primary/info
 * - `Blue800` — light/primary/info-variant
 *
 * **Dark**
 * - `Gray900_2` — dark/surface
 * - `Brown900_3` — dark/surface-container-high, dark/inverse-on-surface
 * - `Brown900_4` — dark/surface-container
 * - `Gray900_4` — dark/surface-container-lowest
 * - `Brown800_2` — dark/surface-container-highest
 * - `Yellow900` — dark/primary-container
 * - `Orange200` — dark/primary
 * - `Brown200` — dark/outline
 * - `Brown300` — dark/outline-variant
 * - `Gray50` — dark/on-surface
 * - `Brown100_3` — dark/on-surface-variant
 * - `Brown900_5` — dark/on-primary
 * - `Yellow100_2` — dark/secondary, dark/primary
 * - `Brown300_2` — dark/secondary-container
 * - `Pink300` — dark/error-primary
 * - `Red900` — dark/error-secondary
 * - `Green900` — dark/primary/info-variant
 *
 * **Общие**
 * - `Black` — dark/on-primary-container, dark/on-secondary-container
 * - `Gray400` — вспомогательный общий цвет
 */
@Stable
object SLColor {
    val White = Color(0xFFFFFFFF)
    val Black = Color(0xFF000000)

    val Orange50 = Color(0xFFFFF1E7)
    val Red50 = Color(0xFFF4E6DA)
    val Brown50 = Color(0xFFEEE0D5)
    val Pink50 = Color(0xFFFFF8F4)
    val Orange50_2 = Color(0xFFFAEBE0)

    val Orange100 = Color(0xFFFFDCBB)
    val Brown500 = Color(0xFF845416)
    val Orange70 = Color(0xFFFEDDBD)

    val Gray900 = Color(0xFF211A14)
    val Brown800 = Color(0xFF50453A)
    val Brown900 = Color(0xFF2B1700)
    val Brown900_2 = Color(0xFF281805)

    val Brown600 = Color(0xFF827568)
    val Brown100_2 = Color(0xFFD4C4B5)
    val Gray600 = Color(0xFF79747E)

    val Red800 = Color(0xFFEC2709)
    val Pink100 = Color(0xFFFEDDD8)
    val Green400 = Color(0xFF34C759)
    val Blue800 = Color(0xFF4A4459)

    val Gray900_2 = Color(0xFF19120C)
    val Brown900_3 = Color(0xFF302921)
    val Brown900_4 = Color(0xFF251E17)
    val Gray900_4 = Color(0xFF130D07)
    val Brown800_2 = Color(0xFF3B332C)

    val Yellow900 = Color(0xFFBE8543)
    val Orange200 = Color(0xFFFFBE77)
    val Brown200 = Color(0xFFB0A092)
    val Brown300 = Color(0xFF8F8174)

    val Gray50 = Color(0xFFFFFAF8)
    val Brown100_3 = Color(0xFFD9C8B9)
    val Brown900_5 = Color(0xFF241200)

    val Yellow100_2 = Color(0xFFE5C5A7)
    val Brown300_2 = Color(0xFFA78C70)

    val Pink300 = Color(0xFFFA7561)
    val Red900 = Color(0xFF8B1604)
    val Green900 = Color(0xFF3B4722)

    val Gray400 = Color(0xFFCAC4D0)
}
