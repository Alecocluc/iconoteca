package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RoundaboutRight: ImageVector
    get() {
        if (_RoundaboutRight != null) {
            return _RoundaboutRight!!
        }
        _RoundaboutRight = ImageVector.Builder(
            name = "RoundaboutRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 840f)
                lineTo(290f, 598f)
                quadTo(199f, 587f, 139.5f, 519f)
                quadTo(80f, 451f, 80f, 360f)
                quadTo(80f, 260f, 150f, 190f)
                quadTo(220f, 120f, 320f, 120f)
                quadTo(411f, 120f, 477f, 180f)
                quadTo(543f, 240f, 557f, 330f)
                lineTo(766f, 330f)
                lineTo(676f, 240f)
                lineTo(718f, 198f)
                lineTo(880f, 360f)
                lineTo(718f, 522f)
                lineTo(676f, 480f)
                lineTo(766f, 390f)
                lineTo(499f, 390f)
                lineTo(499f, 341f)
                quadTo(499f, 272f, 445.5f, 226f)
                quadTo(392f, 180f, 320f, 180f)
                quadTo(245f, 180f, 192.5f, 232.5f)
                quadTo(140f, 285f, 140f, 360f)
                quadTo(140f, 432f, 185.5f, 485f)
                quadTo(231f, 538f, 300f, 538f)
                lineTo(350f, 538f)
                lineTo(350f, 840f)
                lineTo(290f, 840f)
                close()
            }
        }.build()
        return _RoundaboutRight!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutRight: ImageVector? = null
