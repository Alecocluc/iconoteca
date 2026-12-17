package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineStyle: ImageVector
    get() {
        if (_LineStyle != null) {
            return _LineStyle!!
        }
        _LineStyle = ImageVector.Builder(
            name = "LineStyle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 740f)
                lineTo(180f, 740f)
                lineTo(180f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(329f, 620f)
                lineTo(329f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(120f, 560f)
                lineTo(120f, 500f)
                lineTo(450f, 500f)
                lineTo(450f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(120f, 440f)
                lineTo(120f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 440f)
                lineTo(120f, 440f)
                close()
                moveTo(285f, 800f)
                lineTo(285f, 740f)
                lineTo(345f, 740f)
                lineTo(345f, 800f)
                lineTo(285f, 800f)
                close()
                moveTo(375f, 680f)
                lineTo(375f, 620f)
                lineTo(585f, 620f)
                lineTo(585f, 680f)
                lineTo(375f, 680f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 740f)
                lineTo(510f, 740f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(510f, 560f)
                lineTo(510f, 500f)
                lineTo(840f, 500f)
                lineTo(840f, 560f)
                lineTo(510f, 560f)
                close()
                moveTo(615f, 800f)
                lineTo(615f, 740f)
                lineTo(675f, 740f)
                lineTo(675f, 800f)
                lineTo(615f, 800f)
                close()
                moveTo(631f, 680f)
                lineTo(631f, 620f)
                lineTo(840f, 620f)
                lineTo(840f, 680f)
                lineTo(631f, 680f)
                close()
                moveTo(780f, 800f)
                lineTo(780f, 740f)
                lineTo(840f, 740f)
                lineTo(840f, 800f)
                lineTo(780f, 800f)
                close()
            }
        }.build()
        return _LineStyle!!
    }

@Suppress("ObjectPropertyName")
private var _LineStyle: ImageVector? = null
