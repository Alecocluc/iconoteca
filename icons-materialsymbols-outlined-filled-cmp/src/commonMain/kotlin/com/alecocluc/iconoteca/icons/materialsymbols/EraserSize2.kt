package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EraserSize2: ImageVector
    get() {
        if (_EraserSize2 != null) {
            return _EraserSize2!!
        }
        _EraserSize2 = ImageVector.Builder(
            name = "EraserSize2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(309.76f, 760f)
                quadTo(264f, 760f, 232f, 727.94f)
                quadTo(200f, 695.87f, 200f, 650.07f)
                quadTo(200f, 629f, 208f, 608.5f)
                quadTo(216f, 588f, 232f, 572f)
                lineTo(572f, 232f)
                quadTo(588f, 216f, 608.59f, 208f)
                quadTo(629.19f, 200f, 650.24f, 200f)
                quadTo(696f, 200f, 728f, 232.06f)
                quadTo(760f, 264.13f, 760f, 309.93f)
                quadTo(760f, 331f, 752f, 351.5f)
                quadTo(744f, 372f, 728f, 388f)
                lineTo(388f, 728f)
                quadTo(372f, 744f, 351.41f, 752f)
                quadTo(330.81f, 760f, 309.76f, 760f)
                close()
            }
        }.build()
        return _EraserSize2!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSize2: ImageVector? = null
