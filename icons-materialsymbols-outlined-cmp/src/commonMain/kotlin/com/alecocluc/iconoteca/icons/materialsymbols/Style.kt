package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Style: ImageVector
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
                lineTo(129f, 808f)
                quadTo(97f, 794f, 85.5f, 760f)
                quadTo(74f, 726f, 92f, 693f)
                lineTo(152f, 557f)
                lineTo(152f, 815f)
                close()
                moveTo(338f, 893f)
                quadTo(304f, 893f, 280f, 869f)
                quadTo(256f, 845f, 256f, 811f)
                lineTo(256f, 604f)
                lineTo(348f, 866f)
                quadTo(350f, 874f, 354f, 880f)
                quadTo(358f, 886f, 364f, 893f)
                lineTo(338f, 893f)
                close()
                moveTo(526f, 869f)
                quadTo(505f, 878f, 482f, 865f)
                quadTo(459f, 852f, 449f, 829f)
                lineTo(258f, 310f)
                quadTo(248f, 287f, 260f, 265f)
                quadTo(272f, 243f, 297f, 233f)
                lineTo(615f, 118f)
                quadTo(638f, 110f, 660f, 122f)
                quadTo(682f, 134f, 692f, 158f)
                lineTo(883f, 671f)
                quadTo(890f, 696f, 880f, 720f)
                quadTo(870f, 744f, 845f, 753f)
                lineTo(526f, 869f)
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
