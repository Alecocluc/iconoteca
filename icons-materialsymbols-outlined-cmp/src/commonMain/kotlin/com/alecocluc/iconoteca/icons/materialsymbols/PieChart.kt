package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PieChart: ImageVector
    get() {
        if (_PieChart != null) {
            return _PieChart!!
        }
        _PieChart = ImageVector.Builder(
            name = "PieChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 450f)
                lineTo(819f, 450f)
                quadTo(808f, 328f, 720.5f, 238.5f)
                quadTo(633f, 149f, 510f, 141f)
                lineTo(510f, 450f)
                close()
                moveTo(450f, 819f)
                lineTo(450f, 141f)
                quadTo(319f, 152f, 229.5f, 250f)
                quadTo(140f, 348f, 140f, 480f)
                quadTo(140f, 612f, 229.5f, 710f)
                quadTo(319f, 808f, 450f, 819f)
                close()
                moveTo(510f, 819f)
                quadTo(633f, 811f, 720.5f, 721.5f)
                quadTo(808f, 632f, 819f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 819f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _PieChart!!
    }

@Suppress("ObjectPropertyName")
private var _PieChart: ImageVector? = null
