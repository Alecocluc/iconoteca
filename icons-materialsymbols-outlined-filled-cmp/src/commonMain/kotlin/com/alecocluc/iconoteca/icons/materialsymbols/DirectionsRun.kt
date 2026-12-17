package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DirectionsRun: ImageVector
    get() {
        if (_DirectionsRun != null) {
            return _DirectionsRun!!
        }
        _DirectionsRun = ImageVector.Builder(
            name = "DirectionsRun",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 920f)
                lineTo(535f, 681f)
                lineTo(427f, 582f)
                lineTo(385f, 770f)
                lineTo(120f, 715f)
                lineTo(131f, 659f)
                lineTo(330f, 699f)
                lineTo(403f, 330f)
                lineTo(303f, 377f)
                lineTo(303f, 511f)
                lineTo(243f, 511f)
                lineTo(243f, 336f)
                lineTo(407f, 267f)
                quadTo(439f, 253f, 452.5f, 249.5f)
                quadTo(466f, 246f, 480f, 246f)
                quadTo(500f, 246f, 515.5f, 254.5f)
                quadTo(531f, 263f, 542f, 280f)
                lineTo(584f, 347f)
                quadTo(610f, 389f, 655f, 420f)
                quadTo(700f, 451f, 760f, 451f)
                lineTo(760f, 511f)
                quadTo(693f, 511f, 640.5f, 480f)
                quadTo(588f, 449f, 543f, 387f)
                lineTo(504f, 545f)
                lineTo(595f, 629f)
                lineTo(595f, 920f)
                lineTo(535f, 920f)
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
        return _DirectionsRun!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsRun: ImageVector? = null
