package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EuroSymbol: ImageVector
    get() {
        if (_EuroSymbol != null) {
            return _EuroSymbol!!
        }
        _EuroSymbol = ImageVector.Builder(
            name = "EuroSymbol",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(602f, 840f)
                quadTo(480f, 840f, 389f, 772f)
                quadTo(298f, 704f, 269f, 593f)
                lineTo(120f, 593f)
                lineTo(120f, 533f)
                lineTo(255f, 533f)
                quadTo(253f, 521f, 252f, 506.5f)
                quadTo(251f, 492f, 251f, 480f)
                quadTo(251f, 468f, 252f, 453.5f)
                quadTo(253f, 439f, 255f, 427f)
                lineTo(120f, 427f)
                lineTo(120f, 367f)
                lineTo(269f, 367f)
                quadTo(301f, 252f, 390.5f, 186f)
                quadTo(480f, 120f, 602f, 120f)
                quadTo(671f, 120f, 731.5f, 142.5f)
                quadTo(792f, 165f, 841f, 211f)
                lineTo(790f, 262f)
                quadTo(752f, 227f, 703f, 209f)
                quadTo(654f, 191f, 602f, 191f)
                quadTo(506f, 191f, 438.5f, 237.5f)
                quadTo(371f, 284f, 345f, 367f)
                lineTo(603f, 367f)
                lineTo(603f, 427f)
                lineTo(327f, 427f)
                quadTo(324f, 439f, 323f, 453.5f)
                quadTo(322f, 468f, 322f, 480f)
                quadTo(322f, 492f, 323f, 506.5f)
                quadTo(324f, 521f, 327f, 533f)
                lineTo(603f, 533f)
                lineTo(603f, 593f)
                lineTo(345f, 593f)
                quadTo(370f, 678f, 441f, 723.5f)
                quadTo(512f, 769f, 602f, 769f)
                quadTo(654f, 769f, 703.5f, 751f)
                quadTo(753f, 733f, 790f, 698f)
                lineTo(841f, 748f)
                quadTo(788f, 795f, 728f, 817.5f)
                quadTo(668f, 840f, 602f, 840f)
                close()
            }
        }.build()
        return _EuroSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _EuroSymbol: ImageVector? = null
