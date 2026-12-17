package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoneyBag: ImageVector
    get() {
        if (_MoneyBag != null) {
            return _MoneyBag!!
        }
        _MoneyBag = ImageVector.Builder(
            name = "MoneyBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 622f)
                quadTo(455f, 622f, 438f, 604.5f)
                quadTo(421f, 587f, 421f, 562f)
                quadTo(421f, 537f, 438f, 519.5f)
                quadTo(455f, 502f, 480f, 502f)
                quadTo(506f, 502f, 523.5f, 519.5f)
                quadTo(541f, 537f, 541f, 562f)
                quadTo(541f, 587f, 523.5f, 604.5f)
                quadTo(506f, 622f, 480f, 622f)
                close()
                moveTo(309f, 285f)
                lineTo(653f, 285f)
                lineTo(713f, 163f)
                quadTo(721f, 148f, 712f, 134f)
                quadTo(703f, 120f, 686f, 120f)
                lineTo(275f, 120f)
                quadTo(258f, 120f, 249f, 134f)
                quadTo(240f, 148f, 248f, 163f)
                lineTo(309f, 285f)
                close()
                moveTo(332f, 840f)
                lineTo(629f, 840f)
                quadTo(717f, 840f, 779f, 778f)
                quadTo(841f, 716f, 841f, 628f)
                quadTo(840f, 590f, 827.5f, 555.5f)
                quadTo(815f, 521f, 791f, 492f)
                lineTo(669f, 345f)
                lineTo(292f, 345f)
                lineTo(169f, 492f)
                quadTo(146f, 521f, 133f, 555.5f)
                quadTo(120f, 590f, 120f, 628f)
                quadTo(120f, 716f, 182f, 778f)
                quadTo(244f, 840f, 332f, 840f)
                close()
            }
        }.build()
        return _MoneyBag!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBag: ImageVector? = null
