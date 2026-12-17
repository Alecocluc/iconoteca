package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Flag2: ImageVector
    get() {
        if (_Flag2 != null) {
            return _Flag2!!
        }
        _Flag2 = ImageVector.Builder(
            name = "Flag2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 508f)
                lineTo(260f, 850f)
                quadTo(260f, 862.75f, 251.32f, 871.37f)
                quadTo(242.65f, 880f, 229.82f, 880f)
                quadTo(217f, 880f, 208.5f, 871.37f)
                quadTo(200f, 862.75f, 200f, 850f)
                lineTo(200f, 150f)
                quadTo(200f, 137.25f, 208.63f, 128.62f)
                quadTo(217.25f, 120f, 230f, 120f)
                lineTo(793f, 120f)
                quadTo(801.32f, 120f, 807.74f, 123.89f)
                quadTo(814.17f, 127.78f, 817.95f, 134f)
                quadTo(821.73f, 140.22f, 822.87f, 147.61f)
                quadTo(824f, 155f, 820f, 163f)
                lineTo(749f, 314f)
                lineTo(820f, 465f)
                quadTo(824f, 473f, 822.87f, 480.39f)
                quadTo(821.73f, 487.78f, 817.95f, 494f)
                quadTo(814.17f, 500.22f, 807.74f, 504.11f)
                quadTo(801.32f, 508f, 793f, 508f)
                lineTo(260f, 508f)
                close()
                moveTo(260f, 448f)
                lineTo(745f, 448f)
                lineTo(694f, 340f)
                quadTo(688f, 327.87f, 688f, 314f)
                quadTo(688f, 300.13f, 694f, 288f)
                lineTo(745f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 448f)
                close()
                moveTo(260f, 448f)
                lineTo(260f, 180f)
                lineTo(260f, 448f)
                close()
            }
        }.build()
        return _Flag2!!
    }

@Suppress("ObjectPropertyName")
private var _Flag2: ImageVector? = null
