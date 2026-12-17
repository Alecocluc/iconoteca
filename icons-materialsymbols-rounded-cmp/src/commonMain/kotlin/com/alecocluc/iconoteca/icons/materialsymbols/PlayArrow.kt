package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PlayArrow: ImageVector
    get() {
        if (_PlayArrow != null) {
            return _PlayArrow!!
        }
        _PlayArrow = ImageVector.Builder(
            name = "PlayArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 702f)
                lineTo(320f, 252f)
                quadTo(320f, 238f, 329f, 230f)
                quadTo(338f, 222f, 350f, 222f)
                quadTo(354f, 222f, 358f, 223f)
                quadTo(362f, 224f, 366f, 226f)
                lineTo(720f, 452f)
                quadTo(727f, 457f, 730.5f, 463f)
                quadTo(734f, 469f, 734f, 477f)
                quadTo(734f, 485f, 730.5f, 491f)
                quadTo(727f, 497f, 720f, 502f)
                lineTo(366f, 728f)
                quadTo(362f, 730f, 358f, 731f)
                quadTo(354f, 732f, 350f, 732f)
                quadTo(338f, 732f, 329f, 724f)
                quadTo(320f, 716f, 320f, 702f)
                close()
                moveTo(380f, 477f)
                close()
                moveTo(380f, 648f)
                lineTo(649f, 477f)
                lineTo(380f, 306f)
                lineTo(380f, 648f)
                close()
            }
        }.build()
        return _PlayArrow!!
    }

@Suppress("ObjectPropertyName")
private var _PlayArrow: ImageVector? = null
