package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SsidChart: ImageVector
    get() {
        if (_SsidChart != null) {
            return _SsidChart!!
        }
        _SsidChart = ImageVector.Builder(
            name = "SsidChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 621.72f)
                quadTo(120f, 614f, 123.5f, 608.5f)
                quadTo(127f, 603f, 133f, 598f)
                lineTo(198f, 551f)
                quadTo(216f, 538f, 237.66f, 539.9f)
                quadTo(259.32f, 541.8f, 275f, 557f)
                lineTo(484f, 760f)
                lineTo(640f, 636f)
                quadTo(647.94f, 630.22f, 656.97f, 626.61f)
                quadTo(666f, 623f, 677f, 623f)
                lineTo(810f, 623f)
                quadTo(822.75f, 623f, 831.38f, 631.68f)
                quadTo(840f, 640.35f, 840f, 653.18f)
                quadTo(840f, 666f, 831.38f, 674.5f)
                quadTo(822.75f, 683f, 810f, 683f)
                lineTo(676f, 683f)
                lineTo(522f, 807f)
                quadTo(504f, 821f, 482f, 820f)
                quadTo(460f, 819f, 443f, 803f)
                lineTo(233f, 600f)
                lineTo(167f, 647f)
                quadTo(152f, 658f, 136f, 649.51f)
                quadTo(120f, 641.02f, 120f, 621.72f)
                close()
                moveTo(120f, 355f)
                quadTo(120f, 347.5f, 123f, 341.5f)
                quadTo(126f, 335.5f, 132f, 331f)
                lineTo(271f, 230f)
                quadTo(289f, 217f, 310.66f, 218.52f)
                quadTo(332.32f, 220.04f, 348f, 236f)
                lineTo(487f, 375f)
                lineTo(793f, 154f)
                quadTo(808f, 143f, 824f, 151.49f)
                quadTo(840f, 159.98f, 840f, 179.28f)
                quadTo(840f, 187f, 837f, 192.5f)
                quadTo(834f, 198f, 828f, 203f)
                lineTo(522f, 424f)
                quadTo(504f, 437f, 482.34f, 435.48f)
                quadTo(460.68f, 433.96f, 445f, 418f)
                lineTo(306f, 279f)
                lineTo(167f, 380f)
                quadTo(152f, 391f, 136f, 382.57f)
                quadTo(120f, 374.15f, 120f, 355f)
                close()
            }
        }.build()
        return _SsidChart!!
    }

@Suppress("ObjectPropertyName")
private var _SsidChart: ImageVector? = null
