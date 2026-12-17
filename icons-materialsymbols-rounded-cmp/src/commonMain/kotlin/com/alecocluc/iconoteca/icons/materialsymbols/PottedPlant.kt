package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PottedPlant: ImageVector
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
                moveTo(317f, 820f)
                lineTo(643f, 820f)
                lineTo(691f, 630f)
                lineTo(269f, 630f)
                lineTo(317f, 820f)
                close()
                moveTo(317f, 880f)
                quadTo(297f, 880f, 280.71f, 867.46f)
                quadTo(264.43f, 854.92f, 259f, 835f)
                lineTo(207f, 630f)
                lineTo(753f, 630f)
                lineTo(701f, 835f)
                quadTo(695.57f, 854.92f, 679.29f, 867.46f)
                quadTo(663f, 880f, 643f, 880f)
                lineTo(317f, 880f)
                close()
                moveTo(180f, 570f)
                lineTo(780f, 570f)
                lineTo(780f, 470f)
                lineTo(180f, 470f)
                lineTo(180f, 570f)
                close()
                moveTo(480f, 319f)
                quadTo(485f, 231f, 547f, 169f)
                quadTo(609f, 107f, 696f, 86f)
                quadTo(700.23f, 85f, 703.62f, 85.5f)
                quadTo(707f, 86f, 710f, 89f)
                quadTo(713f, 92f, 714f, 95.54f)
                quadTo(715f, 99.07f, 714f, 103f)
                quadTo(697f, 182f, 643f, 241f)
                quadTo(589f, 300f, 510f, 314.74f)
                lineTo(510f, 410f)
                lineTo(810f, 410f)
                quadTo(822.75f, 410f, 831.38f, 418.62f)
                quadTo(840f, 427.25f, 840f, 440f)
                lineTo(840f, 570f)
                quadTo(840f, 594.75f, 822.38f, 612.37f)
                quadTo(804.75f, 630f, 780f, 630f)
                lineTo(180f, 630f)
                quadTo(155.25f, 630f, 137.63f, 612.37f)
                quadTo(120f, 594.75f, 120f, 570f)
                lineTo(120f, 440f)
                quadTo(120f, 427.25f, 128.63f, 418.62f)
                quadTo(137.25f, 410f, 150f, 410f)
                lineTo(450f, 410f)
                lineTo(450f, 315f)
                quadTo(371f, 300f, 317f, 241f)
                quadTo(263f, 182f, 246f, 103f)
                quadTo(245f, 99.07f, 246f, 95.54f)
                quadTo(247f, 92f, 250f, 89f)
                quadTo(253f, 86f, 256.38f, 85f)
                quadTo(259.77f, 84f, 264f, 85f)
                quadTo(352f, 105f, 414f, 168f)
                quadTo(476f, 231f, 480f, 319f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
