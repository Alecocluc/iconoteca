package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SpaceBar: ImageVector
    get() {
        if (_SpaceBar != null) {
            return _SpaceBar!!
        }
        _SpaceBar = ImageVector.Builder(
            name = "SpaceBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 600f)
                lineTo(160f, 360f)
                lineTo(220f, 360f)
                lineTo(220f, 540f)
                lineTo(740f, 540f)
                lineTo(740f, 360f)
                lineTo(800f, 360f)
                lineTo(800f, 600f)
                lineTo(160f, 600f)
                close()
            }
        }.build()
        return _SpaceBar!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceBar: ImageVector? = null
