package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WaterMedium: ImageVector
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
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(728f, 550f)
                lineTo(697f, 550f)
                quadTo(660f, 550f, 629f, 544.5f)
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
                quadTo(611f, 480f, 638f, 485f)
                quadTo(665f, 490f, 696f, 490f)
                lineTo(734f, 490f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(227f, 507f)
                close()
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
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
