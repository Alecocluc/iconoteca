package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Style: ImageVector
    get() {
        if (_Style != null) {
            return _Style!!
        }
        _Style = ImageVector.Builder(
            name = "Style",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 815f)
                lineTo(52f, 784f)
                lineTo(152f, 557f)
                lineTo(152f, 815f)
                close()
                moveTo(256f, 604f)
                lineTo(357f, 893f)
                lineTo(256f, 893f)
                lineTo(256f, 604f)
                close()
                moveTo(471f, 889f)
                lineTo(238f, 254f)
                lineTo(670f, 98f)
                lineTo(905f, 731f)
                lineTo(471f, 889f)
                close()
                moveTo(465f, 365f)
                quadTo(474f, 356f, 474f, 344f)
                quadTo(474f, 332f, 465f, 323f)
                quadTo(456f, 314f, 444f, 314f)
                quadTo(432f, 314f, 423f, 323f)
                quadTo(414f, 332f, 414f, 344f)
                quadTo(414f, 356f, 423f, 365f)
                quadTo(432f, 374f, 444f, 374f)
                quadTo(456f, 374f, 465f, 365f)
                close()
                moveTo(507f, 811f)
                lineTo(825f, 695f)
                lineTo(634f, 176f)
                lineTo(316f, 291f)
                lineTo(507f, 811f)
                close()
                moveTo(316f, 291f)
                lineTo(634f, 176f)
                lineTo(316f, 291f)
                close()
            }
        }.build()
        return _Style!!
    }

@Suppress("ObjectPropertyName")
private var _Style: ImageVector? = null
