package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ComicBubble: ImageVector
    get() {
        if (_ComicBubble != null) {
            return _ComicBubble!!
        }
        _ComicBubble = ImageVector.Builder(
            name = "ComicBubble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 129f)
                lineTo(348.79f, 220.21f)
                lineTo(220.21f, 220.21f)
                lineTo(220.21f, 348.79f)
                lineTo(129f, 440f)
                lineTo(220.21f, 531.21f)
                lineTo(220.21f, 659.79f)
                lineTo(348.79f, 659.79f)
                lineTo(440f, 751f)
                lineTo(544f, 647f)
                lineTo(754f, 754f)
                lineTo(646f, 545f)
                lineTo(751f, 440f)
                lineTo(659.79f, 348.79f)
                lineTo(659.79f, 220.21f)
                lineTo(531.21f, 220.21f)
                lineTo(440f, 129f)
                close()
                moveTo(440f, 44f)
                lineTo(556f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 324f)
                lineTo(836f, 440f)
                lineTo(720f, 556f)
                lineTo(849f, 809f)
                quadTo(854f, 819f, 852.5f, 828f)
                quadTo(851f, 837f, 844f, 844f)
                quadTo(837f, 851f, 828f, 852.5f)
                quadTo(819f, 854f, 809f, 849f)
                lineTo(556f, 720f)
                lineTo(440f, 836f)
                lineTo(324f, 720f)
                lineTo(160f, 720f)
                lineTo(160f, 556f)
                lineTo(44f, 440f)
                lineTo(160f, 324f)
                lineTo(160f, 160f)
                lineTo(324f, 160f)
                lineTo(440f, 44f)
                close()
                moveTo(441f, 442f)
                close()
            }
        }.build()
        return _ComicBubble!!
    }

@Suppress("ObjectPropertyName")
private var _ComicBubble: ImageVector? = null
