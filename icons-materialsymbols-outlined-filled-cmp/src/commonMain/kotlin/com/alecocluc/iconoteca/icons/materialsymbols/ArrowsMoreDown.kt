package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowsMoreDown: ImageVector
    get() {
        if (_ArrowsMoreDown != null) {
            return _ArrowsMoreDown!!
        }
        _ArrowsMoreDown = ImageVector.Builder(
            name = "ArrowsMoreDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(200f, 420f)
                lineTo(260f, 420f)
                lineTo(260f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(420f, 620f)
                lineTo(420f, 200f)
                lineTo(480f, 200f)
                lineTo(480f, 560f)
                lineTo(840f, 560f)
                lineTo(840f, 620f)
                lineTo(420f, 620f)
                close()
            }
        }.build()
        return _ArrowsMoreDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMoreDown: ImageVector? = null
