package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Keep: ImageVector
    get() {
        if (_Keep != null) {
            return _Keep!!
        }
        _Keep = ImageVector.Builder(
            name = "Keep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(634f, 512f)
                lineTo(720f, 589f)
                lineTo(720f, 649f)
                lineTo(510f, 649f)
                lineTo(510f, 890f)
                lineTo(480f, 920f)
                lineTo(450f, 890f)
                lineTo(450f, 649f)
                lineTo(240f, 649f)
                lineTo(240f, 589f)
                lineTo(320f, 512f)
                lineTo(320f, 179f)
                lineTo(270f, 179f)
                lineTo(270f, 119f)
                lineTo(684f, 119f)
                lineTo(684f, 179f)
                lineTo(634f, 179f)
                lineTo(634f, 512f)
                close()
            }
        }.build()
        return _Keep!!
    }

@Suppress("ObjectPropertyName")
private var _Keep: ImageVector? = null
