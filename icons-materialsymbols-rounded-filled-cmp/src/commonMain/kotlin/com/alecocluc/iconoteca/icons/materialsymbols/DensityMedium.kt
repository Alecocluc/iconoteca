package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DensityMedium: ImageVector
    get() {
        if (_DensityMedium != null) {
            return _DensityMedium!!
        }
        _DensityMedium = ImageVector.Builder(
            name = "DensityMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(810f, 450f)
                quadTo(822.75f, 450f, 831.38f, 458.68f)
                quadTo(840f, 467.35f, 840f, 480.18f)
                quadTo(840f, 493f, 831.38f, 501.5f)
                quadTo(822.75f, 510f, 810f, 510f)
                lineTo(150f, 510f)
                close()
                moveTo(150f, 180f)
                quadTo(137.25f, 180f, 128.63f, 171.32f)
                quadTo(120f, 162.65f, 120f, 149.82f)
                quadTo(120f, 137f, 128.63f, 128.5f)
                quadTo(137.25f, 120f, 150f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.68f)
                quadTo(840f, 137.35f, 840f, 150.18f)
                quadTo(840f, 163f, 831.38f, 171.5f)
                quadTo(822.75f, 180f, 810f, 180f)
                lineTo(150f, 180f)
                close()
            }
        }.build()
        return _DensityMedium!!
    }

@Suppress("ObjectPropertyName")
private var _DensityMedium: ImageVector? = null
