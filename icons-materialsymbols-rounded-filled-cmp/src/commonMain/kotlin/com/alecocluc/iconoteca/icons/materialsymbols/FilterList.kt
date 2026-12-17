package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FilterList: ImageVector
    get() {
        if (_FilterList != null) {
            return _FilterList!!
        }
        _FilterList = ImageVector.Builder(
            name = "FilterList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 720f)
                quadTo(417.25f, 720f, 408.63f, 711.32f)
                quadTo(400f, 702.65f, 400f, 689.82f)
                quadTo(400f, 677f, 408.63f, 668.5f)
                quadTo(417.25f, 660f, 430f, 660f)
                lineTo(530f, 660f)
                quadTo(542.75f, 660f, 551.38f, 668.68f)
                quadTo(560f, 677.35f, 560f, 690.18f)
                quadTo(560f, 703f, 551.38f, 711.5f)
                quadTo(542.75f, 720f, 530f, 720f)
                lineTo(430f, 720f)
                close()
                moveTo(270f, 510f)
                quadTo(257.25f, 510f, 248.63f, 501.32f)
                quadTo(240f, 492.65f, 240f, 479.82f)
                quadTo(240f, 467f, 248.63f, 458.5f)
                quadTo(257.25f, 450f, 270f, 450f)
                lineTo(690f, 450f)
                quadTo(702.75f, 450f, 711.38f, 458.68f)
                quadTo(720f, 467.35f, 720f, 480.18f)
                quadTo(720f, 493f, 711.38f, 501.5f)
                quadTo(702.75f, 510f, 690f, 510f)
                lineTo(270f, 510f)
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
        return _FilterList!!
    }

@Suppress("ObjectPropertyName")
private var _FilterList: ImageVector? = null
