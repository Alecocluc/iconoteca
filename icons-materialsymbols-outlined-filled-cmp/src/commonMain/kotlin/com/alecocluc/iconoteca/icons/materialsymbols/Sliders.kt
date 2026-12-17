package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 600f)
                quadTo(148f, 600f, 114.5f, 566.5f)
                quadTo(81f, 533f, 81f, 480f)
                quadTo(81f, 427f, 114.5f, 393.5f)
                quadTo(148f, 360f, 201f, 360f)
                lineTo(759f, 360f)
                quadTo(812f, 360f, 845.5f, 393.5f)
                quadTo(879f, 427f, 879f, 480f)
                quadTo(879f, 533f, 845.5f, 566.5f)
                quadTo(812f, 600f, 759f, 600f)
                lineTo(201f, 600f)
                close()
                moveTo(566f, 540f)
                lineTo(763f, 540f)
                quadTo(789f, 540f, 806f, 523f)
                quadTo(823f, 506f, 823f, 480f)
                quadTo(823f, 446f, 806f, 433f)
                quadTo(789f, 420f, 763f, 420f)
                lineTo(566f, 420f)
                lineTo(566f, 540f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
