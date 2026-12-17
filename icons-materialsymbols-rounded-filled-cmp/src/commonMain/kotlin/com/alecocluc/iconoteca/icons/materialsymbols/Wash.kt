package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Wash: ImageVector
    get() {
        if (_Wash != null) {
            return _Wash!!
        }
        _Wash = ImageVector.Builder(
            name = "Wash",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 880f)
                quadTo(167f, 880f, 123.5f, 836.5f)
                quadTo(80f, 793f, 80f, 730f)
                lineTo(80f, 514f)
                quadTo(80f, 486f, 93.5f, 461f)
                quadTo(107f, 436f, 130f, 421f)
                lineTo(434f, 225f)
                quadTo(445f, 217f, 455.5f, 220.5f)
                quadTo(466f, 224f, 474f, 232f)
                quadTo(489f, 247f, 491.5f, 267.5f)
                quadTo(494f, 288f, 483f, 306f)
                lineTo(424f, 400f)
                lineTo(770f, 400f)
                quadTo(783f, 400f, 791.5f, 408.5f)
                quadTo(800f, 417f, 800f, 430f)
                quadTo(800f, 442f, 791.5f, 451f)
                quadTo(783f, 460f, 770f, 460f)
                lineTo(480f, 460f)
                lineTo(480f, 540f)
                lineTo(850f, 540f)
                quadTo(863f, 540f, 871.5f, 548.5f)
                quadTo(880f, 557f, 880f, 570f)
                quadTo(880f, 582f, 871.5f, 591f)
                quadTo(863f, 600f, 850f, 600f)
                lineTo(480f, 600f)
                lineTo(480f, 680f)
                lineTo(810f, 680f)
                quadTo(823f, 680f, 831.5f, 688.5f)
                quadTo(840f, 697f, 840f, 710f)
                quadTo(840f, 722f, 831.5f, 731f)
                quadTo(823f, 740f, 810f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 820f)
                lineTo(730f, 820f)
                quadTo(743f, 820f, 751.5f, 828.5f)
                quadTo(760f, 837f, 760f, 850f)
                quadTo(760f, 862f, 751.5f, 871f)
                quadTo(743f, 880f, 730f, 880f)
                lineTo(230f, 880f)
                close()
                moveTo(647.5f, 272.5f)
                quadTo(620f, 245f, 620f, 210f)
                quadTo(620f, 168f, 647f, 126.5f)
                quadTo(674f, 85f, 698f, 53f)
                quadTo(703f, 47f, 710f, 47f)
                quadTo(717f, 47f, 722f, 53f)
                quadTo(746f, 85f, 773f, 126.5f)
                quadTo(800f, 168f, 800f, 210f)
                quadTo(800f, 245f, 772.5f, 272.5f)
                quadTo(745f, 300f, 710f, 300f)
                quadTo(675f, 300f, 647.5f, 272.5f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
