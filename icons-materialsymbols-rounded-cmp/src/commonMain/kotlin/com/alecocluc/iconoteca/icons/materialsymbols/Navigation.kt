package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Navigation: ImageVector
    get() {
        if (_Navigation != null) {
            return _Navigation!!
        }
        _Navigation = ImageVector.Builder(
            name = "Navigation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 708f)
                lineTo(207f, 832f)
                quadTo(197.25f, 837f, 188.63f, 834.5f)
                quadTo(180f, 832f, 174f, 826.11f)
                quadTo(168f, 820.23f, 165.5f, 811.4f)
                quadTo(163f, 802.57f, 168f, 793f)
                lineTo(453f, 143f)
                quadTo(456.65f, 134f, 464.3f, 129.5f)
                quadTo(471.96f, 125f, 479.98f, 125f)
                quadTo(488f, 125f, 495.67f, 129.5f)
                quadTo(503.35f, 134f, 507f, 143f)
                lineTo(792f, 793f)
                quadTo(797f, 802.57f, 794.5f, 811.4f)
                quadTo(792f, 820.23f, 786f, 826.11f)
                quadTo(780f, 832f, 771.38f, 834.5f)
                quadTo(762.75f, 837f, 753f, 832f)
                lineTo(480f, 708f)
                close()
                moveTo(258f, 742f)
                lineTo(480f, 644f)
                lineTo(702f, 742f)
                lineTo(480f, 228f)
                lineTo(258f, 742f)
                close()
                moveTo(480f, 644f)
                close()
            }
        }.build()
        return _Navigation!!
    }

@Suppress("ObjectPropertyName")
private var _Navigation: ImageVector? = null
