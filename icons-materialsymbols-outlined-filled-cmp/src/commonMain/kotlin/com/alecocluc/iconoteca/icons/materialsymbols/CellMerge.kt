package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CellMerge: ImageVector
    get() {
        if (_CellMerge != null) {
            return _CellMerge!!
        }
        _CellMerge = ImageVector.Builder(
            name = "CellMerge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 830f)
                lineTo(130f, 610f)
                lineTo(190f, 610f)
                lineTo(190f, 770f)
                lineTo(350f, 770f)
                lineTo(350f, 830f)
                lineTo(130f, 830f)
                close()
                moveTo(610f, 830f)
                lineTo(610f, 770f)
                lineTo(770f, 770f)
                lineTo(770f, 610f)
                lineTo(830f, 610f)
                lineTo(830f, 830f)
                lineTo(610f, 830f)
                close()
                moveTo(287f, 619f)
                lineTo(244f, 577f)
                lineTo(311f, 510f)
                lineTo(90f, 510f)
                lineTo(90f, 450f)
                lineTo(311f, 450f)
                lineTo(244f, 383f)
                lineTo(287f, 341f)
                lineTo(426f, 480f)
                lineTo(287f, 619f)
                close()
                moveTo(673f, 619f)
                lineTo(534f, 480f)
                lineTo(673f, 341f)
                lineTo(716f, 383f)
                lineTo(649f, 450f)
                lineTo(870f, 450f)
                lineTo(870f, 510f)
                lineTo(649f, 510f)
                lineTo(716f, 577f)
                lineTo(673f, 619f)
                close()
                moveTo(130f, 350f)
                lineTo(130f, 130f)
                lineTo(350f, 130f)
                lineTo(350f, 190f)
                lineTo(190f, 190f)
                lineTo(190f, 350f)
                lineTo(130f, 350f)
                close()
                moveTo(770f, 350f)
                lineTo(770f, 190f)
                lineTo(610f, 190f)
                lineTo(610f, 130f)
                lineTo(830f, 130f)
                lineTo(830f, 350f)
                lineTo(770f, 350f)
                close()
            }
        }.build()
        return _CellMerge!!
    }

@Suppress("ObjectPropertyName")
private var _CellMerge: ImageVector? = null
