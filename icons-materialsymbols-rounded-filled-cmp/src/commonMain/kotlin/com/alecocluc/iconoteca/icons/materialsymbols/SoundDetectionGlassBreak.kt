package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SoundDetectionGlassBreak: ImageVector
    get() {
        if (_SoundDetectionGlassBreak != null) {
            return _SoundDetectionGlassBreak!!
        }
        _SoundDetectionGlassBreak = ImageVector.Builder(
            name = "SoundDetectionGlassBreak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 658f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 219f)
                lineTo(538f, 557f)
                lineTo(422f, 441f)
                quadTo(412.95f, 432f, 401.63f, 427.5f)
                quadTo(390.32f, 423f, 379f, 423f)
                quadTo(368f, 423f, 357.04f, 427.5f)
                quadTo(346.07f, 432f, 337f, 441f)
                lineTo(120f, 658f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 744f)
                lineTo(380f, 483f)
                lineTo(496f, 599f)
                quadTo(505.05f, 608.39f, 516.37f, 612.7f)
                quadTo(527.68f, 617f, 539f, 617f)
                quadTo(551f, 617f, 562.5f, 612f)
                quadTo(574f, 607f, 583f, 597f)
                lineTo(840f, 309f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _SoundDetectionGlassBreak!!
    }

@Suppress("ObjectPropertyName")
private var _SoundDetectionGlassBreak: ImageVector? = null
