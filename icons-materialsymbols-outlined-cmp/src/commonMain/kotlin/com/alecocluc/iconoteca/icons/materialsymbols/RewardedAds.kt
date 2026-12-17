package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RewardedAds: ImageVector
    get() {
        if (_RewardedAds != null) {
            return _RewardedAds!!
        }
        _RewardedAds = ImageVector.Builder(
            name = "RewardedAds",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(542.5f, 417.5f)
                quadTo(568f, 392f, 568f, 355f)
                quadTo(568f, 318f, 542.5f, 292.5f)
                quadTo(517f, 267f, 480f, 267f)
                quadTo(443f, 267f, 417.5f, 292.5f)
                quadTo(392f, 318f, 392f, 355f)
                quadTo(392f, 392f, 417.5f, 417.5f)
                quadTo(443f, 443f, 480f, 443f)
                quadTo(517f, 443f, 542.5f, 417.5f)
                close()
                moveTo(298f, 840f)
                lineTo(298f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 632f)
                quadTo(396f, 621f, 354f, 585.5f)
                quadTo(312f, 550f, 296f, 497f)
                quadTo(222f, 489f, 171f, 437f)
                quadTo(120f, 385f, 120f, 312f)
                lineTo(120f, 268f)
                quadTo(120f, 243f, 137.5f, 225.5f)
                quadTo(155f, 208f, 180f, 208f)
                lineTo(284f, 208f)
                lineTo(284f, 120f)
                lineTo(676f, 120f)
                lineTo(676f, 208f)
                lineTo(780f, 208f)
                quadTo(805f, 208f, 822.5f, 225.5f)
                quadTo(840f, 243f, 840f, 268f)
                lineTo(840f, 312f)
                quadTo(840f, 385f, 789f, 437f)
                quadTo(738f, 489f, 664f, 497f)
                quadTo(648f, 550f, 606f, 585.5f)
                quadTo(564f, 621f, 510f, 632f)
                lineTo(510f, 780f)
                lineTo(662f, 780f)
                lineTo(662f, 840f)
                lineTo(298f, 840f)
                close()
                moveTo(284f, 434f)
                lineTo(284f, 268f)
                lineTo(180f, 268f)
                lineTo(180f, 312f)
                quadTo(180f, 357f, 209.5f, 390.5f)
                quadTo(239f, 424f, 284f, 434f)
                close()
                moveTo(576.5f, 535f)
                quadTo(616f, 495f, 616f, 438f)
                lineTo(616f, 180f)
                lineTo(344f, 180f)
                lineTo(344f, 438f)
                quadTo(344f, 495f, 383.5f, 535f)
                quadTo(423f, 575f, 480f, 575f)
                quadTo(537f, 575f, 576.5f, 535f)
                close()
                moveTo(676f, 434f)
                quadTo(721f, 424f, 750.5f, 390.5f)
                quadTo(780f, 357f, 780f, 312f)
                lineTo(780f, 268f)
                lineTo(676f, 268f)
                lineTo(676f, 434f)
                close()
                moveTo(480f, 377f)
                close()
            }
        }.build()
        return _RewardedAds!!
    }

@Suppress("ObjectPropertyName")
private var _RewardedAds: ImageVector? = null
