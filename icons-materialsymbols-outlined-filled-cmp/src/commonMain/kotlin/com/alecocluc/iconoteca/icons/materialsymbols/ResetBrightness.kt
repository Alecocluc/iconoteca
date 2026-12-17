package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetBrightness: ImageVector
    get() {
        if (_ResetBrightness != null) {
            return _ResetBrightness!!
        }
        _ResetBrightness = ImageVector.Builder(
            name = "ResetBrightness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(687f, 897f)
                lineTo(629.73f, 839.73f)
                lineTo(534.27f, 839.73f)
                lineTo(534.27f, 744.27f)
                lineTo(477f, 687f)
                lineTo(534.27f, 629.73f)
                lineTo(534.27f, 534.27f)
                lineTo(629.73f, 534.27f)
                lineTo(687f, 477f)
                lineTo(744.27f, 534.27f)
                lineTo(839.73f, 534.27f)
                lineTo(839.73f, 629.73f)
                lineTo(897f, 687f)
                lineTo(839.73f, 744.27f)
                lineTo(839.73f, 839.73f)
                lineTo(744.27f, 839.73f)
                lineTo(687f, 897f)
                close()
                moveTo(687f, 802f)
                quadTo(735f, 802f, 768.5f, 768.44f)
                quadTo(802f, 734.88f, 802f, 686.94f)
                quadTo(802f, 639f, 768.46f, 605.5f)
                quadTo(734.92f, 572f, 687f, 572f)
                lineTo(687f, 802f)
                close()
                moveTo(835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(354.64f, 180f, 267.32f, 267.32f)
                quadTo(180f, 354.64f, 180f, 480f)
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
        return _ResetBrightness!!
    }

@Suppress("ObjectPropertyName")
private var _ResetBrightness: ImageVector? = null
