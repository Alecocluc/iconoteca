package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LooksOne: ImageVector
    get() {
        if (_LooksOne != null) {
            return _LooksOne!!
        }
        _LooksOne = ImageVector.Builder(
            name = "LooksOne",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(492f, 683f)
                lineTo(552f, 683f)
                lineTo(552f, 277f)
                lineTo(409f, 277f)
                lineTo(409f, 337f)
                lineTo(492f, 337f)
                lineTo(492f, 683f)
                close()
                moveTo(840f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _LooksOne!!
    }

@Suppress("ObjectPropertyName")
private var _LooksOne: ImageVector? = null
