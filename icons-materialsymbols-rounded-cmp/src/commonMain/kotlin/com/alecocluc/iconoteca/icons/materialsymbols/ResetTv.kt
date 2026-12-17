package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ResetTv: ImageVector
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
                moveTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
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
                lineTo(880f, 317f)
                quadTo(880f, 329.75f, 871.32f, 338.37f)
                quadTo(862.65f, 347f, 849.82f, 347f)
                quadTo(837f, 347f, 828.5f, 338.37f)
                quadTo(820f, 329.75f, 820f, 317f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 467f)
                lineTo(487f, 467f)
                lineTo(556f, 535f)
                quadTo(565f, 544f, 565f, 556f)
                quadTo(565f, 568f, 556f, 577f)
                quadTo(547f, 586f, 535f, 586f)
                quadTo(523f, 586f, 514f, 577f)
                lineTo(394f, 458f)
                quadTo(385f, 449f, 385f, 437f)
                quadTo(385f, 425f, 394f, 416f)
                lineTo(514f, 296f)
                quadTo(523f, 287f, 535f, 287f)
                quadTo(547f, 287f, 556f, 296f)
                quadTo(565f, 305f, 565f, 317f)
                quadTo(565f, 329f, 556f, 338f)
                lineTo(487f, 407f)
                lineTo(820f, 407f)
                quadTo(843f, 407f, 861.5f, 425.5f)
                quadTo(880f, 444f, 880f, 467f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(510f, 437f)
                close()
            }
        }.build()
        return _ResetTv!!
    }

@Suppress("ObjectPropertyName")
private var _ResetTv: ImageVector? = null
