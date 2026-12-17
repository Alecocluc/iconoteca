package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NestFoundSavings: ImageVector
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
                moveTo(180f, 740f)
                lineTo(384f, 740f)
                lineTo(480f, 836f)
                lineTo(576f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 740f)
                close()
                moveTo(480f, 443f)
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
                moveTo(480f, 570f)
                quadTo(463f, 570f, 445f, 564f)
                quadTo(427f, 558f, 408f, 549f)
                lineTo(545f, 413f)
                lineTo(502f, 371f)
                lineTo(366f, 507f)
                quadTo(358f, 488f, 354f, 471f)
                quadTo(350f, 454f, 350f, 439.8f)
                quadTo(350f, 383f, 389f, 346.5f)
                quadTo(428f, 310f, 480f, 310f)
                lineTo(610f, 310f)
                lineTo(610f, 440f)
                quadTo(610f, 494.17f, 572.08f, 532.08f)
                quadTo(534.17f, 570f, 480f, 570f)
                close()
                moveTo(455f, 460f)
                close()
            }
        }.build()
        return _NestFoundSavings!!
    }

@Suppress("ObjectPropertyName")
private var _NestFoundSavings: ImageVector? = null
