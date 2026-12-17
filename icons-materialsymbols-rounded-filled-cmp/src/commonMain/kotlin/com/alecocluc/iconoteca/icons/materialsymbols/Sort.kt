package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Sort: ImageVector
    get() {
        if (_Sort != null) {
            return _Sort!!
        }
        _Sort = ImageVector.Builder(
            name = "Sort",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 720f)
                quadTo(137.25f, 720f, 128.63f, 711.32f)
                quadTo(120f, 702.65f, 120f, 689.82f)
                quadTo(120f, 677f, 128.63f, 668.5f)
                quadTo(137.25f, 660f, 150f, 660f)
                lineTo(330f, 660f)
                quadTo(342.75f, 660f, 351.38f, 668.68f)
                quadTo(360f, 677.35f, 360f, 690.18f)
                quadTo(360f, 703f, 351.38f, 711.5f)
                quadTo(342.75f, 720f, 330f, 720f)
                lineTo(150f, 720f)
                close()
                moveTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(570f, 450f)
                quadTo(582.75f, 450f, 591.38f, 458.68f)
                quadTo(600f, 467.35f, 600f, 480.18f)
                quadTo(600f, 493f, 591.38f, 501.5f)
                quadTo(582.75f, 510f, 570f, 510f)
                lineTo(150f, 510f)
                close()
                moveTo(150f, 300f)
                quadTo(137.25f, 300f, 128.63f, 291.32f)
                quadTo(120f, 282.65f, 120f, 269.82f)
                quadTo(120f, 257f, 128.63f, 248.5f)
                quadTo(137.25f, 240f, 150f, 240f)
                lineTo(810f, 240f)
                quadTo(822.75f, 240f, 831.38f, 248.68f)
                quadTo(840f, 257.35f, 840f, 270.18f)
                quadTo(840f, 283f, 831.38f, 291.5f)
                quadTo(822.75f, 300f, 810f, 300f)
                lineTo(150f, 300f)
                close()
            }
        }.build()
        return _Sort!!
    }

@Suppress("ObjectPropertyName")
private var _Sort: ImageVector? = null
