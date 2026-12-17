package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShadesClosed: ImageVector
    get() {
        if (_ShadesClosed != null) {
            return _ShadesClosed!!
        }
        _ShadesClosed = ImageVector.Builder(
            name = "ShadesClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(463f, 880f)
                quadTo(454f, 880f, 446.5f, 875f)
                quadTo(439f, 870f, 435f, 862f)
                quadTo(418f, 830f, 388f, 810f)
                quadTo(358f, 790f, 320f, 790f)
                quadTo(281f, 790f, 249.5f, 810f)
                quadTo(218f, 830f, 201f, 862f)
                quadTo(197f, 870f, 190.5f, 875f)
                quadTo(184f, 880f, 175f, 880f)
                lineTo(150f, 880f)
                quadTo(137f, 880f, 128.5f, 871.5f)
                quadTo(120f, 863f, 120f, 850f)
                lineTo(120f, 140f)
                lineTo(109f, 140f)
                quadTo(97f, 140f, 88.5f, 131.5f)
                quadTo(80f, 123f, 80f, 110f)
                quadTo(80f, 98f, 88.5f, 89f)
                quadTo(97f, 80f, 110f, 80f)
                lineTo(850f, 80f)
                quadTo(862f, 80f, 871f, 89f)
                quadTo(880f, 98f, 880f, 110f)
                quadTo(880f, 123f, 871f, 131.5f)
                quadTo(862f, 140f, 850f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 850f)
                quadTo(840f, 863f, 831.5f, 871.5f)
                quadTo(823f, 880f, 810f, 880f)
                lineTo(783f, 880f)
                quadTo(774f, 880f, 767f, 875f)
                quadTo(760f, 870f, 756f, 862f)
                quadTo(740f, 830f, 709f, 810f)
                quadTo(678f, 790f, 640f, 790f)
                quadTo(601f, 790f, 570.5f, 810f)
                quadTo(540f, 830f, 523f, 862f)
                quadTo(519f, 870f, 512f, 875f)
                quadTo(505f, 880f, 496f, 880f)
                lineTo(463f, 880f)
                close()
                moveTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(450f, 733f)
                lineTo(510f, 733f)
                lineTo(510f, 140f)
                close()
            }
        }.build()
        return _ShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _ShadesClosed: ImageVector? = null
