package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextDecrease: ImageVector
    get() {
        if (_TextDecrease != null) {
            return _TextDecrease!!
        }
        _TextDecrease = ImageVector.Builder(
            name = "TextDecrease",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 510f)
                quadTo(627f, 510f, 618.5f, 501.5f)
                quadTo(610f, 493f, 610f, 480f)
                quadTo(610f, 467f, 618.5f, 458.5f)
                quadTo(627f, 450f, 640f, 450f)
                lineTo(890f, 450f)
                quadTo(903f, 450f, 911.5f, 458.5f)
                quadTo(920f, 467f, 920f, 480f)
                quadTo(920f, 493f, 911.5f, 501.5f)
                quadTo(903f, 510f, 890f, 510f)
                lineTo(640f, 510f)
                close()
                moveTo(172f, 610f)
                lineTo(123f, 738f)
                quadTo(119f, 748f, 110.5f, 754f)
                quadTo(102f, 760f, 91f, 760f)
                quadTo(72f, 760f, 62f, 744.5f)
                quadTo(52f, 729f, 59f, 712f)
                lineTo(251f, 224f)
                quadTo(256f, 213f, 265f, 206.5f)
                quadTo(274f, 200f, 285f, 200f)
                lineTo(315f, 200f)
                quadTo(326f, 200f, 335f, 206.5f)
                quadTo(344f, 213f, 349f, 224f)
                lineTo(541f, 713f)
                quadTo(548f, 730f, 537.5f, 745f)
                quadTo(527f, 760f, 509f, 760f)
                quadTo(498f, 760f, 489f, 754f)
                quadTo(480f, 748f, 476f, 737f)
                lineTo(428f, 610f)
                lineTo(172f, 610f)
                close()
                moveTo(196f, 546f)
                lineTo(404f, 546f)
                lineTo(302f, 275f)
                lineTo(298f, 275f)
                lineTo(196f, 546f)
                close()
            }
        }.build()
        return _TextDecrease!!
    }

@Suppress("ObjectPropertyName")
private var _TextDecrease: ImageVector? = null
