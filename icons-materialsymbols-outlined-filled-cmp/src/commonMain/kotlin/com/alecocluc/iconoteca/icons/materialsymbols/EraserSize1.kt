package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EraserSize1: ImageVector
    get() {
        if (_EraserSize1 != null) {
            return _EraserSize1!!
        }
        _EraserSize1 = ImageVector.Builder(
            name = "EraserSize1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 760f)
                quadTo(243f, 760f, 221.5f, 738.73f)
                quadTo(200f, 717.45f, 200f, 687.58f)
                quadTo(200f, 674f, 205f, 661.5f)
                quadTo(210f, 649f, 221f, 638f)
                lineTo(638f, 221f)
                quadTo(649f, 210f, 662.18f, 205f)
                quadTo(675.36f, 200f, 689f, 200f)
                quadTo(718.29f, 200f, 739.14f, 221.15f)
                quadTo(760f, 242.3f, 760f, 272f)
                quadTo(760f, 286f, 754.98f, 299.21f)
                quadTo(749.96f, 312.43f, 739f, 323f)
                lineTo(323f, 739f)
                quadTo(312.26f, 749.96f, 299.29f, 754.98f)
                quadTo(286.32f, 760f, 272f, 760f)
                close()
            }
        }.build()
        return _EraserSize1!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSize1: ImageVector? = null
