package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NestFoundSavings: ImageVector
    get() {
        if (_NestFoundSavings != null) {
            return _NestFoundSavings!!
        }
        _NestFoundSavings = ImageVector.Builder(
            name = "NestFoundSavings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 781.5f)
                quadTo(120f, 763f, 120f, 740f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(803f, 80f, 821.5f, 98f)
                quadTo(840f, 116f, 840f, 140f)
                lineTo(840f, 740f)
                quadTo(840f, 763f, 821.5f, 781.5f)
                quadTo(803f, 800f, 780f, 800f)
                lineTo(600f, 800f)
                lineTo(501f, 899f)
                quadTo(492f, 908f, 480f, 908f)
                quadTo(468f, 908f, 459f, 899f)
                lineTo(360f, 800f)
                close()
                moveTo(480f, 630f)
                quadTo(561f, 630f, 615.5f, 573f)
                quadTo(670f, 516f, 670f, 440f)
                lineTo(670f, 280f)
                quadTo(670f, 267f, 661.5f, 258.5f)
                quadTo(653f, 250f, 640f, 250f)
                lineTo(480f, 250f)
                quadTo(403f, 250f, 346.5f, 304.5f)
                quadTo(290f, 359f, 290f, 440f)
                quadTo(290f, 469f, 299f, 495.5f)
                quadTo(308f, 522f, 325f, 548f)
                lineTo(303f, 570f)
                quadTo(294f, 579f, 294f, 591f)
                quadTo(294f, 603f, 303f, 612f)
                quadTo(312f, 621f, 324f, 621f)
                quadTo(336f, 621f, 345f, 612f)
                lineTo(366f, 592f)
                quadTo(392f, 610f, 421f, 620f)
                quadTo(450f, 630f, 480f, 630f)
                close()
                moveTo(532f, 413.5f)
                quadTo(532f, 426f, 523f, 435f)
                lineTo(430f, 528f)
                quadTo(421f, 537f, 409f, 537f)
                quadTo(397f, 537f, 388f, 528f)
                quadTo(379f, 519f, 378.5f, 507f)
                quadTo(378f, 495f, 387f, 486f)
                lineTo(481f, 392f)
                quadTo(490f, 383f, 502f, 383f)
                quadTo(514f, 383f, 523f, 392f)
                quadTo(532f, 401f, 532f, 413.5f)
                close()
            }
        }.build()
        return _NestFoundSavings!!
    }

@Suppress("ObjectPropertyName")
private var _NestFoundSavings: ImageVector? = null
