package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HomeImprovementAndTools: ImageVector
    get() {
        if (_HomeImprovementAndTools != null) {
            return _HomeImprovementAndTools!!
        }
        _HomeImprovementAndTools = ImageVector.Builder(
            name = "HomeImprovementAndTools",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(597f, 258f)
                lineTo(597f, 409f)
                lineTo(363f, 409f)
                lineTo(363f, 258f)
                lineTo(240f, 80f)
                close()
                moveTo(363f, 469f)
                lineTo(597f, 469f)
                lineTo(597f, 587f)
                lineTo(363f, 587f)
                lineTo(363f, 469f)
                close()
                moveTo(363f, 647f)
                lineTo(597f, 647f)
                lineTo(597f, 763f)
                lineTo(480f, 880f)
                lineTo(363f, 763.5f)
                lineTo(363f, 647f)
                close()
            }
        }.build()
        return _HomeImprovementAndTools!!
    }

@Suppress("ObjectPropertyName")
private var _HomeImprovementAndTools: ImageVector? = null
