package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TotalDissolvedSolids: ImageVector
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
                moveTo(167f, 492f)
                quadTo(187f, 401f, 265f, 298.5f)
                quadTo(343f, 196f, 480f, 80f)
                quadTo(617f, 196f, 695f, 298.5f)
                quadTo(773f, 401f, 793f, 492f)
                lineTo(731f, 492f)
                quadTo(711f, 420f, 647.5f, 335.5f)
                quadTo(584f, 251f, 480f, 160f)
                quadTo(376f, 251f, 312.5f, 335.5f)
                quadTo(249f, 420f, 229f, 492f)
                lineTo(167f, 492f)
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
                moveTo(160f, 552f)
                lineTo(246f, 552f)
                lineTo(168f, 630f)
                quadTo(163f, 611f, 161.5f, 591.5f)
                quadTo(160f, 572f, 160f, 552f)
                close()
                moveTo(480f, 492f)
                close()
            }
        }.build()
        return _TotalDissolvedSolids!!
    }

@Suppress("ObjectPropertyName")
private var _TotalDissolvedSolids: ImageVector? = null
