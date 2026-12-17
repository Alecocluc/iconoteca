package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ClearAll: ImageVector
    get() {
        if (_ClearAll != null) {
            return _ClearAll!!
        }
        _ClearAll = ImageVector.Builder(
            name = "ClearAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.32f)
                quadTo(120f, 662.65f, 120f, 649.82f)
                quadTo(120f, 637f, 128.63f, 628.5f)
                quadTo(137.25f, 620f, 150f, 620f)
                lineTo(650f, 620f)
                quadTo(662.75f, 620f, 671.38f, 628.68f)
                quadTo(680f, 637.35f, 680f, 650.18f)
                quadTo(680f, 663f, 671.38f, 671.5f)
                quadTo(662.75f, 680f, 650f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(230f, 510f)
                quadTo(217.25f, 510f, 208.63f, 501.32f)
                quadTo(200f, 492.65f, 200f, 479.82f)
                quadTo(200f, 467f, 208.63f, 458.5f)
                quadTo(217.25f, 450f, 230f, 450f)
                lineTo(730f, 450f)
                quadTo(742.75f, 450f, 751.38f, 458.68f)
                quadTo(760f, 467.35f, 760f, 480.18f)
                quadTo(760f, 493f, 751.38f, 501.5f)
                quadTo(742.75f, 510f, 730f, 510f)
                lineTo(230f, 510f)
                close()
                moveTo(310f, 340f)
                quadTo(297.25f, 340f, 288.63f, 331.32f)
                quadTo(280f, 322.65f, 280f, 309.82f)
                quadTo(280f, 297f, 288.63f, 288.5f)
                quadTo(297.25f, 280f, 310f, 280f)
                lineTo(810f, 280f)
                quadTo(822.75f, 280f, 831.38f, 288.68f)
                quadTo(840f, 297.35f, 840f, 310.18f)
                quadTo(840f, 323f, 831.38f, 331.5f)
                quadTo(822.75f, 340f, 810f, 340f)
                lineTo(310f, 340f)
                close()
            }
        }.build()
        return _ClearAll!!
    }

@Suppress("ObjectPropertyName")
private var _ClearAll: ImageVector? = null
