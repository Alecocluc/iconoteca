package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LegendToggle: ImageVector
    get() {
        if (_LegendToggle != null) {
            return _LegendToggle!!
        }
        _LegendToggle = ImageVector.Builder(
            name = "LegendToggle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(160f, 590f)
                lineTo(160f, 530f)
                lineTo(800f, 530f)
                lineTo(800f, 590f)
                lineTo(160f, 590f)
                close()
                moveTo(160f, 416f)
                lineTo(160f, 345f)
                lineTo(400f, 200f)
                lineTo(600f, 342f)
                lineTo(800f, 200f)
                lineTo(800f, 275f)
                lineTo(600f, 416f)
                lineTo(397f, 272f)
                lineTo(160f, 416f)
                close()
            }
        }.build()
        return _LegendToggle!!
    }

@Suppress("ObjectPropertyName")
private var _LegendToggle: ImageVector? = null
