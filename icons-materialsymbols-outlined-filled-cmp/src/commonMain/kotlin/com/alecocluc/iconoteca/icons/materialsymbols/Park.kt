package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(538f, 880f)
                lineTo(423f, 880f)
                lineTo(423f, 731f)
                lineTo(120f, 731f)
                lineTo(309f, 457f)
                lineTo(214f, 457f)
                lineTo(480f, 80f)
                lineTo(746f, 457f)
                lineTo(652f, 457f)
                lineTo(840f, 731f)
                lineTo(538f, 731f)
                lineTo(538f, 880f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
