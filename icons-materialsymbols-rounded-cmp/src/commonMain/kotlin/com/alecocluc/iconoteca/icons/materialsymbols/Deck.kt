package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Deck: ImageVector
    get() {
        if (_Deck != null) {
            return _Deck!!
        }
        _Deck = ImageVector.Builder(
            name = "Deck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 850f)
                lineTo(450f, 360f)
                lineTo(128f, 360f)
                quadTo(117f, 360f, 113.5f, 349.5f)
                quadTo(110f, 339f, 119f, 333f)
                lineTo(463f, 92f)
                quadTo(471.17f, 87f, 480.09f, 87f)
                quadTo(489f, 87f, 497f, 92f)
                lineTo(841f, 333f)
                quadTo(850f, 339f, 846.5f, 349.5f)
                quadTo(843f, 360f, 832f, 360f)
                lineTo(510f, 360f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                close()
                moveTo(480f, 300f)
                lineTo(690f, 300f)
                lineTo(270f, 300f)
                lineTo(480f, 300f)
                close()
                moveTo(120f, 850f)
                lineTo(120f, 668.93f)
                lineTo(93f, 523f)
                quadTo(91f, 511f, 98.5f, 501f)
                quadTo(106f, 491f, 118.36f, 489f)
                quadTo(130f, 487f, 139.5f, 493.5f)
                quadTo(149f, 500f, 151f, 512f)
                lineTo(178f, 650f)
                lineTo(310f, 650f)
                quadTo(322.75f, 650f, 331.38f, 658.62f)
                quadTo(340f, 667.25f, 340f, 680f)
                lineTo(340f, 850f)
                quadTo(340f, 862.75f, 331.32f, 871.37f)
                quadTo(322.65f, 880f, 309.82f, 880f)
                quadTo(297f, 880f, 288.5f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 710f)
                lineTo(180f, 710f)
                lineTo(180f, 850f)
                quadTo(180f, 862.75f, 171.32f, 871.37f)
                quadTo(162.65f, 880f, 149.82f, 880f)
                quadTo(137f, 880f, 128.5f, 871.37f)
                quadTo(120f, 862.75f, 120f, 850f)
                close()
                moveTo(620f, 850f)
                lineTo(620f, 680f)
                quadTo(620f, 667.25f, 628.63f, 658.62f)
                quadTo(637.25f, 650f, 650f, 650f)
                lineTo(782f, 650f)
                lineTo(809f, 512f)
                quadTo(811f, 500f, 821f, 493.5f)
                quadTo(831f, 487f, 843f, 489f)
                quadTo(855f, 491f, 862f, 501f)
                quadTo(869f, 511f, 867f, 523f)
                lineTo(840f, 668.93f)
                lineTo(840f, 850f)
                quadTo(840f, 862.75f, 831.32f, 871.37f)
                quadTo(822.65f, 880f, 809.82f, 880f)
                quadTo(797f, 880f, 788.5f, 871.37f)
                quadTo(780f, 862.75f, 780f, 850f)
                lineTo(780f, 710f)
                lineTo(680f, 710f)
                lineTo(680f, 850f)
                quadTo(680f, 862.75f, 671.32f, 871.37f)
                quadTo(662.65f, 880f, 649.82f, 880f)
                quadTo(637f, 880f, 628.5f, 871.37f)
                quadTo(620f, 862.75f, 620f, 850f)
                close()
                moveTo(270f, 300f)
                lineTo(690f, 300f)
                lineTo(480f, 153f)
                lineTo(270f, 300f)
                close()
            }
        }.build()
        return _Deck!!
    }

@Suppress("ObjectPropertyName")
private var _Deck: ImageVector? = null
