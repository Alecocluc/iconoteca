package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Inventory: ImageVector
    get() {
        if (_Inventory != null) {
            return _Inventory!!
        }
        _Inventory = ImageVector.Builder(
            name = "Inventory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620f, 715f)
                lineTo(838f, 497f)
                quadTo(847f, 488f, 859f, 488.5f)
                quadTo(871f, 489f, 880f, 498f)
                quadTo(889f, 507f, 889f, 519.5f)
                quadTo(889f, 532f, 880f, 541f)
                lineTo(641f, 780f)
                quadTo(632f, 789f, 620f, 789f)
                quadTo(608f, 789f, 599f, 780f)
                lineTo(481f, 662f)
                quadTo(472f, 653f, 472.5f, 640.5f)
                quadTo(473f, 628f, 482f, 619f)
                quadTo(491f, 610f, 503.5f, 610f)
                quadTo(516f, 610f, 525f, 619f)
                lineTo(620f, 715f)
                close()
                moveTo(180f, 840f)
                quadTo(154f, 840f, 137f, 823f)
                quadTo(120f, 806f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 154f, 137f, 137f)
                quadTo(154f, 120f, 180f, 120f)
                lineTo(382f, 120f)
                quadTo(389f, 85f, 416.5f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543.5f, 62.5f)
                quadTo(571f, 85f, 578f, 120f)
                lineTo(780f, 120f)
                quadTo(806f, 120f, 823f, 137f)
                quadTo(840f, 154f, 840f, 180f)
                lineTo(840f, 357f)
                quadTo(840f, 369.75f, 831.32f, 378.37f)
                quadTo(822.65f, 387f, 809.82f, 387f)
                quadTo(797f, 387f, 788.5f, 378.37f)
                quadTo(780f, 369.75f, 780f, 357f)
                lineTo(780f, 180f)
                lineTo(720f, 180f)
                lineTo(720f, 240f)
                quadTo(720f, 252.75f, 711.38f, 261.37f)
                quadTo(702.75f, 270f, 690f, 270f)
                lineTo(270f, 270f)
                quadTo(257.25f, 270f, 248.63f, 261.37f)
                quadTo(240f, 252.75f, 240f, 240f)
                lineTo(240f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(401f, 780f)
                quadTo(413.75f, 780f, 422.38f, 788.68f)
                quadTo(431f, 797.35f, 431f, 810.18f)
                quadTo(431f, 823f, 422.38f, 831.5f)
                quadTo(413.75f, 840f, 401f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(508.5f, 168.5f)
                quadTo(520f, 157f, 520f, 140f)
                quadTo(520f, 123f, 508.5f, 111.5f)
                quadTo(497f, 100f, 480f, 100f)
                quadTo(463f, 100f, 451.5f, 111.5f)
                quadTo(440f, 123f, 440f, 140f)
                quadTo(440f, 157f, 451.5f, 168.5f)
                quadTo(463f, 180f, 480f, 180f)
                quadTo(497f, 180f, 508.5f, 168.5f)
                close()
            }
        }.build()
        return _Inventory!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory: ImageVector? = null
