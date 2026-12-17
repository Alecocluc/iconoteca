package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DirectionsWalk: ImageVector
    get() {
        if (_DirectionsWalk != null) {
            return _DirectionsWalk!!
        }
        _DirectionsWalk = ImageVector.Builder(
            name = "DirectionsWalk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(278f, 920f)
                lineTo(394f, 334f)
                lineTo(293f, 377f)
                lineTo(293f, 510f)
                lineTo(232f, 510f)
                lineTo(232f, 337f)
                lineTo(424f, 256f)
                quadTo(438f, 250f, 453.5f, 248.5f)
                quadTo(469f, 247f, 484f, 250f)
                quadTo(501f, 253f, 513.5f, 261f)
                quadTo(526f, 269f, 534f, 281f)
                lineTo(576f, 347f)
                quadTo(607f, 395f, 653.5f, 422.5f)
                quadTo(700f, 450f, 753f, 450f)
                lineTo(753f, 510f)
                quadTo(683f, 508f, 629.5f, 479.5f)
                quadTo(576f, 451f, 533f, 392f)
                lineTo(495f, 544f)
                lineTo(587f, 627f)
                lineTo(587f, 920f)
                lineTo(527f, 920f)
                lineTo(527f, 680f)
                lineTo(419f, 582f)
                lineTo(340f, 920f)
                lineTo(278f, 920f)
                close()
                moveTo(488.5f, 184.5f)
                quadTo(467f, 163f, 467f, 133f)
                quadTo(467f, 103f, 488.5f, 81.5f)
                quadTo(510f, 60f, 540f, 60f)
                quadTo(570f, 60f, 591.5f, 81.5f)
                quadTo(613f, 103f, 613f, 133f)
                quadTo(613f, 163f, 591.5f, 184.5f)
                quadTo(570f, 206f, 540f, 206f)
                quadTo(510f, 206f, 488.5f, 184.5f)
                close()
            }
        }.build()
        return _DirectionsWalk!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsWalk: ImageVector? = null
