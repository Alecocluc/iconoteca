package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ComicBubble: ImageVector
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
                moveTo(754f, 754f)
                lineTo(646f, 545f)
                lineTo(751f, 440f)
                lineTo(659.79f, 348.79f)
                lineTo(659.79f, 220.21f)
                lineTo(531.21f, 220.21f)
                lineTo(440f, 129f)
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
                close()
                moveTo(844f, 844f)
                quadTo(837f, 851f, 828f, 852.5f)
                quadTo(819f, 854f, 809f, 849f)
                lineTo(556f, 720f)
                lineTo(461f, 815f)
                quadTo(452f, 824f, 440f, 824f)
                quadTo(428f, 824f, 419f, 815f)
                lineTo(323.94f, 720f)
                lineTo(190f, 720f)
                quadTo(177.25f, 720f, 168.63f, 711.37f)
                quadTo(160f, 702.75f, 160f, 690f)
                lineTo(160f, 556.06f)
                lineTo(65f, 461f)
                quadTo(56f, 452f, 56f, 440f)
                quadTo(56f, 428f, 65f, 419f)
                lineTo(160f, 323.94f)
                lineTo(160f, 190f)
                quadTo(160f, 177.25f, 168.63f, 168.62f)
                quadTo(177.25f, 160f, 190f, 160f)
                lineTo(323.94f, 160f)
                lineTo(419f, 65f)
                quadTo(428f, 56f, 440f, 56f)
                quadTo(452f, 56f, 461f, 65f)
                lineTo(556.06f, 160f)
                lineTo(690f, 160f)
                quadTo(702.75f, 160f, 711.38f, 168.62f)
                quadTo(720f, 177.25f, 720f, 190f)
                lineTo(720f, 323.94f)
                lineTo(815f, 419f)
                quadTo(824f, 428f, 824f, 440f)
                quadTo(824f, 452f, 815f, 461f)
                lineTo(720f, 556f)
                lineTo(849f, 809f)
                quadTo(854f, 819f, 852.5f, 828f)
                quadTo(851f, 837f, 844f, 844f)
                close()
                moveTo(441f, 442f)
                close()
            }
        }.build()
        return _ComicBubble!!
    }

@Suppress("ObjectPropertyName")
private var _ComicBubble: ImageVector? = null
