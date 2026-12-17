package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PottedPlant: ImageVector
    get() {
        if (_PottedPlant != null) {
            return _PottedPlant!!
        }
        _PottedPlant = ImageVector.Builder(
            name = "PottedPlant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(317f, 880f)
                quadTo(297f, 880f, 280.5f, 867.5f)
                quadTo(264f, 855f, 259f, 835f)
                lineTo(207f, 630f)
                lineTo(753f, 630f)
                lineTo(701f, 835f)
                quadTo(696f, 855f, 679.5f, 867.5f)
                quadTo(663f, 880f, 643f, 880f)
                lineTo(317f, 880f)
                close()
                moveTo(480f, 319f)
                quadTo(485f, 231f, 547f, 169f)
                quadTo(609f, 107f, 696f, 86f)
                quadTo(700f, 85f, 703.5f, 85.5f)
                quadTo(707f, 86f, 710f, 89f)
                quadTo(713f, 92f, 714f, 95.5f)
                quadTo(715f, 99f, 714f, 103f)
                quadTo(697f, 182f, 643f, 241f)
                quadTo(589f, 300f, 510f, 315f)
                lineTo(510f, 410f)
                lineTo(810f, 410f)
                quadTo(823f, 410f, 831.5f, 418.5f)
                quadTo(840f, 427f, 840f, 440f)
                lineTo(840f, 540f)
                quadTo(840f, 565f, 822.5f, 582.5f)
                quadTo(805f, 600f, 780f, 600f)
                lineTo(180f, 600f)
                quadTo(155f, 600f, 137.5f, 582.5f)
                quadTo(120f, 565f, 120f, 540f)
                lineTo(120f, 440f)
                quadTo(120f, 427f, 128.5f, 418.5f)
                quadTo(137f, 410f, 150f, 410f)
                lineTo(450f, 410f)
                lineTo(450f, 315f)
                quadTo(371f, 300f, 317f, 241f)
                quadTo(263f, 182f, 246f, 103f)
                quadTo(245f, 99f, 246f, 95.5f)
                quadTo(247f, 92f, 250f, 89f)
                quadTo(253f, 86f, 256.5f, 85f)
                quadTo(260f, 84f, 264f, 85f)
                quadTo(352f, 105f, 414f, 168f)
                quadTo(476f, 231f, 480f, 319f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
