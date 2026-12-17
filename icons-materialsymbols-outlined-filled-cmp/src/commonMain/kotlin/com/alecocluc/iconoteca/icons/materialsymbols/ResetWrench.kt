package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetWrench: ImageVector
    get() {
        if (_ResetWrench != null) {
            return _ResetWrench!!
        }
        _ResetWrench = ImageVector.Builder(
            name = "ResetWrench",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(653f, 752f)
                lineTo(565f, 840f)
                lineTo(480f, 755f)
                lineTo(568f, 667f)
                quadTo(564f, 656f, 562f, 644f)
                quadTo(560f, 632f, 560f, 620f)
                quadTo(560f, 562f, 601f, 521f)
                quadTo(642f, 480f, 700f, 480f)
                quadTo(718f, 480f, 735f, 484.5f)
                quadTo(752f, 489f, 767f, 497f)
                lineTo(672f, 592f)
                lineTo(728f, 648f)
                lineTo(823f, 554f)
                quadTo(831f, 569f, 835.5f, 585.5f)
                quadTo(840f, 602f, 840f, 620f)
                quadTo(840f, 678f, 799f, 719f)
                quadTo(758f, 760f, 700f, 760f)
                quadTo(687f, 760f, 675.5f, 758f)
                quadTo(664f, 756f, 653f, 752f)
                close()
                moveTo(835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(614f, 120f, 713.5f, 206f)
                quadTo(813f, 292f, 835f, 420f)
                close()
            }
        }.build()
        return _ResetWrench!!
    }

@Suppress("ObjectPropertyName")
private var _ResetWrench: ImageVector? = null
