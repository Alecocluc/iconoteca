package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TotalDissolvedSolids: ImageVector
    get() {
        if (_TotalDissolvedSolids != null) {
            return _TotalDissolvedSolids!!
        }
        _TotalDissolvedSolids = ImageVector.Builder(
            name = "TotalDissolvedSolids",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 160f)
                quadTo(386f, 243f, 325f, 320f)
                quadTo(264f, 397f, 238f, 465f)
                quadTo(233f, 476f, 222.5f, 481.5f)
                quadTo(212f, 487f, 200f, 484f)
                quadTo(188f, 480f, 182f, 469.5f)
                quadTo(176f, 459f, 180f, 448f)
                quadTo(217f, 346f, 299.5f, 255.5f)
                quadTo(382f, 165f, 460f, 97f)
                quadTo(465f, 93f, 470f, 91f)
                quadTo(475f, 89f, 480f, 89f)
                quadTo(485f, 89f, 490.5f, 91f)
                quadTo(496f, 93f, 500f, 97f)
                quadTo(576f, 164f, 659.5f, 254.5f)
                quadTo(743f, 345f, 780f, 448f)
                quadTo(784f, 459f, 778f, 469.5f)
                quadTo(772f, 480f, 760f, 484f)
                quadTo(748f, 487f, 737.5f, 481.5f)
                quadTo(727f, 476f, 722f, 465f)
                quadTo(696f, 397f, 635f, 320f)
                quadTo(574f, 243f, 480f, 160f)
                close()
                moveTo(799f, 552f)
                quadTo(799f, 577f, 796f, 602f)
                quadTo(793f, 627f, 786f, 651f)
                lineTo(568f, 869f)
                quadTo(544f, 875f, 519.5f, 878f)
                quadTo(495f, 881f, 470f, 880f)
                lineTo(799f, 552f)
                close()
                moveTo(586f, 552f)
                lineTo(672f, 552f)
                lineTo(364f, 860f)
                quadTo(349f, 854f, 334.5f, 847f)
                quadTo(320f, 840f, 306f, 831f)
                lineTo(586f, 552f)
                close()
                moveTo(373f, 552f)
                lineTo(459f, 552f)
                lineTo(238f, 772f)
                quadTo(228f, 761f, 219.5f, 748.5f)
                quadTo(211f, 736f, 203f, 722f)
                lineTo(373f, 552f)
                close()
                moveTo(246f, 552f)
                lineTo(168f, 630f)
                quadTo(166f, 619f, 164f, 607.5f)
                quadTo(162f, 596f, 161f, 585f)
                quadTo(160f, 571f, 169.5f, 561.5f)
                quadTo(179f, 552f, 193f, 552f)
                lineTo(246f, 552f)
                close()
                moveTo(480f, 492f)
                close()
            }
        }.build()
        return _TotalDissolvedSolids!!
    }

@Suppress("ObjectPropertyName")
private var _TotalDissolvedSolids: ImageVector? = null
