package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChartData: ImageVector
    get() {
        if (_ChartData != null) {
            return _ChartData!!
        }
        _ChartData = ImageVector.Builder(
            name = "ChartData",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(418f, 505f)
                lineTo(477f, 564f)
                quadTo(485.07f, 572f, 497.53f, 572f)
                quadTo(510f, 572f, 519f, 564f)
                lineTo(650f, 433f)
                lineTo(650f, 481f)
                quadTo(650f, 493f, 658.63f, 501.5f)
                quadTo(667.25f, 510f, 680f, 510f)
                quadTo(692f, 510f, 701f, 501.37f)
                quadTo(710f, 492.75f, 710f, 480f)
                lineTo(710f, 360f)
                quadTo(710f, 348f, 701f, 339f)
                quadTo(692f, 330f, 680f, 330f)
                lineTo(559f, 330f)
                quadTo(547f, 330f, 538.5f, 339f)
                quadTo(530f, 348f, 530f, 360.5f)
                quadTo(530f, 373f, 538.63f, 381.5f)
                quadTo(547.25f, 390f, 560f, 390f)
                lineTo(607f, 390f)
                lineTo(498f, 500f)
                lineTo(439f, 441f)
                quadTo(430f, 432f, 417.53f, 432f)
                quadTo(405.07f, 432f, 397f, 441f)
                lineTo(275f, 563f)
                quadTo(266f, 572f, 266f, 584.53f)
                quadTo(266f, 597.05f, 275.39f, 605.16f)
                quadTo(284f, 614f, 296.47f, 614f)
                quadTo(308.93f, 614f, 317f, 605f)
                lineTo(418f, 505f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ChartData!!
    }

@Suppress("ObjectPropertyName")
private var _ChartData: ImageVector? = null
