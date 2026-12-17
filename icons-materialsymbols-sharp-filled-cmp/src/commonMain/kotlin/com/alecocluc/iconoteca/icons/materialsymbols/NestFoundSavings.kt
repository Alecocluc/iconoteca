package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NestFoundSavings: ImageVector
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
                moveTo(480f, 920f)
                lineTo(360f, 800f)
                lineTo(120f, 800f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 800f)
                lineTo(600f, 800f)
                lineTo(480f, 920f)
                close()
                moveTo(480.1f, 630f)
                quadTo(561f, 630f, 615.5f, 573f)
                quadTo(670f, 516f, 670f, 440f)
                lineTo(670f, 250f)
                lineTo(480f, 250f)
                quadTo(403.05f, 250f, 346.52f, 304.27f)
                quadTo(290f, 358.55f, 290f, 440.43f)
                quadTo(290f, 469f, 299f, 495.5f)
                quadTo(308f, 522f, 325f, 548f)
                lineTo(282f, 591f)
                lineTo(324f, 633f)
                lineTo(365f, 592f)
                quadTo(392f, 610.46f, 421f, 620.23f)
                quadTo(450f, 630f, 480.1f, 630f)
                close()
                moveTo(366f, 507f)
                lineTo(502f, 371f)
                lineTo(544f, 413f)
                lineTo(408f, 549f)
                lineTo(366f, 507f)
                close()
            }
        }.build()
        return _NestFoundSavings!!
    }

@Suppress("ObjectPropertyName")
private var _NestFoundSavings: ImageVector? = null
