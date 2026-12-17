package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Emergency: ImageVector
    get() {
        if (_Emergency != null) {
            return _Emergency!!
        }
        _Emergency = ImageVector.Builder(
            name = "Emergency",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(426f, 824f)
                lineTo(426f, 574f)
                lineTo(210f, 699f)
                lineTo(155f, 606f)
                lineTo(372f, 480f)
                lineTo(156f, 355f)
                lineTo(210f, 262f)
                lineTo(426f, 387f)
                lineTo(426f, 136f)
                lineTo(534f, 136f)
                lineTo(534f, 387f)
                lineTo(750f, 262f)
                lineTo(804f, 355f)
                lineTo(588f, 480f)
                lineTo(805f, 606f)
                lineTo(750f, 699f)
                lineTo(534f, 574f)
                lineTo(534f, 824f)
                lineTo(426f, 824f)
                close()
            }
        }.build()
        return _Emergency!!
    }

@Suppress("ObjectPropertyName")
private var _Emergency: ImageVector? = null
