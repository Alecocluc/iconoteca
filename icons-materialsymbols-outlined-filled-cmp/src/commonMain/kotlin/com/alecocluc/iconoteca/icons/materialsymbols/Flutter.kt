package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flutter: ImageVector
    get() {
        if (_Flutter != null) {
            return _Flutter!!
        }
        _Flutter = ImageVector.Builder(
            name = "Flutter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 615f)
                lineTo(100f, 480f)
                lineTo(540f, 40f)
                lineTo(811f, 40f)
                lineTo(236f, 615f)
                close()
                moveTo(540f, 920f)
                lineTo(303f, 683f)
                lineTo(540f, 446f)
                lineTo(811f, 446f)
                lineTo(574f, 683f)
                lineTo(811f, 920f)
                lineTo(540f, 920f)
                close()
            }
        }.build()
        return _Flutter!!
    }

@Suppress("ObjectPropertyName")
private var _Flutter: ImageVector? = null
