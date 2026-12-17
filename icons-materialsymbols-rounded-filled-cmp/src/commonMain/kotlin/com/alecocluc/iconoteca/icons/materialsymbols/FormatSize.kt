package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatSize: ImageVector
    get() {
        if (_FormatSize != null) {
            return _FormatSize!!
        }
        _FormatSize = ImageVector.Builder(
            name = "FormatSize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 260f)
                lineTo(410f, 260f)
                quadTo(389.17f, 260f, 374.58f, 245.38f)
                quadTo(360f, 230.76f, 360f, 209.88f)
                quadTo(360f, 189f, 374.58f, 174.5f)
                quadTo(389.17f, 160f, 410f, 160f)
                lineTo(830f, 160f)
                quadTo(850.83f, 160f, 865.42f, 174.62f)
                quadTo(880f, 189.24f, 880f, 210.12f)
                quadTo(880f, 231f, 865.42f, 245.5f)
                quadTo(850.83f, 260f, 830f, 260f)
                lineTo(670f, 260f)
                lineTo(670f, 750f)
                quadTo(670f, 770.83f, 655.38f, 785.42f)
                quadTo(640.76f, 800f, 619.88f, 800f)
                quadTo(599f, 800f, 584.5f, 785.42f)
                quadTo(570f, 770.83f, 570f, 750f)
                lineTo(570f, 260f)
                close()
                moveTo(210f, 460f)
                lineTo(130f, 460f)
                quadTo(109.17f, 460f, 94.58f, 445.38f)
                quadTo(80f, 430.76f, 80f, 409.88f)
                quadTo(80f, 389f, 94.58f, 374.5f)
                quadTo(109.17f, 360f, 130f, 360f)
                lineTo(390f, 360f)
                quadTo(410.83f, 360f, 425.42f, 374.62f)
                quadTo(440f, 389.24f, 440f, 410.12f)
                quadTo(440f, 431f, 425.42f, 445.5f)
                quadTo(410.83f, 460f, 390f, 460f)
                lineTo(310f, 460f)
                lineTo(310f, 750f)
                quadTo(310f, 770.83f, 295.38f, 785.42f)
                quadTo(280.76f, 800f, 259.88f, 800f)
                quadTo(239f, 800f, 224.5f, 785.42f)
                quadTo(210f, 770.83f, 210f, 750f)
                lineTo(210f, 460f)
                close()
            }
        }.build()
        return _FormatSize!!
    }

@Suppress("ObjectPropertyName")
private var _FormatSize: ImageVector? = null
