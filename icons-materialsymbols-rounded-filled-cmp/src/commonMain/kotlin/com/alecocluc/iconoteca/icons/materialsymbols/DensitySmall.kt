package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DensitySmall: ImageVector
    get() {
        if (_DensitySmall != null) {
            return _DensitySmall!!
        }
        _DensitySmall = ImageVector.Builder(
            name = "DensitySmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 880f)
                quadTo(137.25f, 880f, 128.63f, 871.32f)
                quadTo(120f, 862.65f, 120f, 849.82f)
                quadTo(120f, 837f, 128.63f, 828.5f)
                quadTo(137.25f, 820f, 150f, 820f)
                lineTo(810f, 820f)
                quadTo(822.75f, 820f, 831.38f, 828.68f)
                quadTo(840f, 837.35f, 840f, 850.18f)
                quadTo(840f, 863f, 831.38f, 871.5f)
                quadTo(822.75f, 880f, 810f, 880f)
                lineTo(150f, 880f)
                close()
                moveTo(150f, 633f)
                quadTo(137.25f, 633f, 128.63f, 624.32f)
                quadTo(120f, 615.65f, 120f, 602.82f)
                quadTo(120f, 590f, 128.63f, 581.5f)
                quadTo(137.25f, 573f, 150f, 573f)
                lineTo(810f, 573f)
                quadTo(822.75f, 573f, 831.38f, 581.68f)
                quadTo(840f, 590.35f, 840f, 603.18f)
                quadTo(840f, 616f, 831.38f, 624.5f)
                quadTo(822.75f, 633f, 810f, 633f)
                lineTo(150f, 633f)
                close()
                moveTo(150f, 387f)
                quadTo(137.25f, 387f, 128.63f, 378.32f)
                quadTo(120f, 369.65f, 120f, 356.82f)
                quadTo(120f, 344f, 128.63f, 335.5f)
                quadTo(137.25f, 327f, 150f, 327f)
                lineTo(810f, 327f)
                quadTo(822.75f, 327f, 831.38f, 335.68f)
                quadTo(840f, 344.35f, 840f, 357.18f)
                quadTo(840f, 370f, 831.38f, 378.5f)
                quadTo(822.75f, 387f, 810f, 387f)
                lineTo(150f, 387f)
                close()
                moveTo(150f, 140f)
                quadTo(137.25f, 140f, 128.63f, 131.32f)
                quadTo(120f, 122.65f, 120f, 109.82f)
                quadTo(120f, 97f, 128.63f, 88.5f)
                quadTo(137.25f, 80f, 150f, 80f)
                lineTo(810f, 80f)
                quadTo(822.75f, 80f, 831.38f, 88.68f)
                quadTo(840f, 97.35f, 840f, 110.18f)
                quadTo(840f, 123f, 831.38f, 131.5f)
                quadTo(822.75f, 140f, 810f, 140f)
                lineTo(150f, 140f)
                close()
            }
        }.build()
        return _DensitySmall!!
    }

@Suppress("ObjectPropertyName")
private var _DensitySmall: ImageVector? = null
