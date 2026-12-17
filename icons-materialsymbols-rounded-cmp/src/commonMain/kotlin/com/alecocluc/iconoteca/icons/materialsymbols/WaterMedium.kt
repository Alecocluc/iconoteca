package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterMedium: ImageVector
    get() {
        if (_WaterMedium != null) {
            return _WaterMedium!!
        }
        _WaterMedium = ImageVector.Builder(
            name = "WaterMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235f, 572f)
                lineTo(262.24f, 820f)
                lineTo(698f, 820f)
                lineTo(728f, 550f)
                lineTo(697f, 550f)
                quadTo(659.75f, 550f, 628.88f, 544.5f)
                quadTo(598f, 539f, 544f, 524f)
                quadTo(519f, 517f, 494.5f, 513.5f)
                quadTo(470f, 510f, 444f, 510f)
                quadTo(388f, 510f, 334.5f, 526f)
                quadTo(281f, 542f, 235f, 572f)
                close()
                moveTo(227f, 507f)
                quadTo(275f, 480f, 331.5f, 465f)
                quadTo(388f, 450f, 444f, 450f)
                quadTo(474f, 450f, 503.5f, 454f)
                quadTo(533f, 458f, 560f, 466f)
                quadTo(611.13f, 480f, 638.23f, 485f)
                quadTo(665.32f, 490f, 696f, 490f)
                lineTo(734f, 490f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(227f, 507f)
                close()
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.5f, 865f)
                quadTo(204f, 850f, 202f, 827f)
                lineTo(127f, 147f)
                quadTo(124f, 120f, 141.84f, 100f)
                quadTo(159.67f, 80f, 187f, 80f)
                lineTo(773f, 80f)
                quadTo(800.33f, 80f, 818.16f, 100f)
                quadTo(836f, 120f, 833f, 147f)
                lineTo(758f, 827f)
                quadTo(756f, 850f, 738.5f, 865f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
                moveTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(262f, 820f)
                close()
            }
        }.build()
        return _WaterMedium!!
    }

@Suppress("ObjectPropertyName")
private var _WaterMedium: ImageVector? = null
