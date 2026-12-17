package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ConnectingAirports: ImageVector
    get() {
        if (_ConnectingAirports != null) {
            return _ConnectingAirports!!
        }
        _ConnectingAirports = ImageVector.Builder(
            name = "ConnectingAirports",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(249f, 551f)
                lineTo(327f, 346f)
                lineTo(184f, 346f)
                lineTo(128f, 428f)
                lineTo(80f, 428f)
                lineTo(118f, 295f)
                lineTo(80f, 163f)
                lineTo(128f, 163f)
                lineTo(184f, 245f)
                lineTo(327f, 245f)
                lineTo(249f, 40f)
                lineTo(309f, 40f)
                lineTo(452f, 245f)
                lineTo(584f, 245f)
                quadTo(605f, 245f, 620f, 259.5f)
                quadTo(635f, 274f, 635f, 295f)
                quadTo(635f, 316f, 620f, 331f)
                quadTo(605f, 346f, 584f, 346f)
                lineTo(452f, 346f)
                lineTo(309f, 551f)
                lineTo(249f, 551f)
                close()
                moveTo(652f, 920f)
                lineTo(509f, 715f)
                lineTo(377f, 715f)
                quadTo(356f, 715f, 341f, 700f)
                quadTo(326f, 685f, 326f, 664f)
                quadTo(326f, 643f, 341f, 628.5f)
                quadTo(356f, 614f, 377f, 614f)
                lineTo(509f, 614f)
                lineTo(652f, 409f)
                lineTo(712f, 409f)
                lineTo(633f, 614f)
                lineTo(777f, 614f)
                lineTo(833f, 532f)
                lineTo(880f, 532f)
                lineTo(842f, 664f)
                lineTo(880f, 797f)
                lineTo(833f, 797f)
                lineTo(777f, 715f)
                lineTo(633f, 715f)
                lineTo(712f, 920f)
                lineTo(652f, 920f)
                close()
            }
        }.build()
        return _ConnectingAirports!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectingAirports: ImageVector? = null
