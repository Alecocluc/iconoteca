package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PenSize4: ImageVector
    get() {
        if (_PenSize4 != null) {
            return _PenSize4!!
        }
        _PenSize4 = ImageVector.Builder(
            name = "PenSize4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 659.86f)
                quadTo(210f, 622f, 236f, 596f)
                lineTo(596f, 236f)
                quadTo(622.18f, 210f, 660.09f, 210f)
                quadTo(698f, 210f, 724f, 236.14f)
                quadTo(750f, 262.28f, 750f, 300.14f)
                quadTo(750f, 338f, 724f, 364f)
                lineTo(364f, 724f)
                quadTo(337.82f, 750f, 299.91f, 750f)
                quadTo(262f, 750f, 236f, 723.86f)
                quadTo(210f, 697.72f, 210f, 659.86f)
                close()
            }
        }.build()
        return _PenSize4!!
    }

@Suppress("ObjectPropertyName")
private var _PenSize4: ImageVector? = null
