package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ProcessChart: ImageVector
    get() {
        if (_ProcessChart != null) {
            return _ProcessChart!!
        }
        _ProcessChart = ImageVector.Builder(
            name = "ProcessChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 733f)
                lineTo(67f, 706f)
                lineTo(310f, 227f)
                lineTo(363f, 254f)
                lineTo(120f, 733f)
                close()
                moveTo(384f, 733f)
                lineTo(331f, 706f)
                lineTo(574f, 227f)
                lineTo(627f, 254f)
                lineTo(384f, 733f)
                close()
                moveTo(648f, 733f)
                lineTo(595f, 706f)
                lineTo(838f, 227f)
                lineTo(891f, 254f)
                lineTo(648f, 733f)
                close()
            }
        }.build()
        return _ProcessChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProcessChart: ImageVector? = null
