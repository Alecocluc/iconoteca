package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ResetTv: ImageVector
    get() {
        if (_ResetTv != null) {
            return _ResetTv!!
        }
        _ResetTv = ImageVector.Builder(
            name = "ResetTv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 407f)
                lineTo(487f, 407f)
                lineTo(556f, 338f)
                quadTo(565f, 329f, 565f, 317f)
                quadTo(565f, 305f, 556f, 296f)
                quadTo(547f, 287f, 535f, 287f)
                quadTo(523f, 287f, 514f, 296f)
                lineTo(394f, 416f)
                quadTo(385f, 425f, 385f, 437f)
                quadTo(385f, 449f, 394f, 458f)
                lineTo(514f, 577f)
                quadTo(523f, 585f, 535f, 585.5f)
                quadTo(547f, 586f, 556f, 577f)
                quadTo(565f, 568f, 565f, 556f)
                quadTo(565f, 544f, 556f, 535f)
                lineTo(487f, 467f)
                lineTo(880f, 467f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                close()
            }
        }.build()
        return _ResetTv!!
    }

@Suppress("ObjectPropertyName")
private var _ResetTv: ImageVector? = null
