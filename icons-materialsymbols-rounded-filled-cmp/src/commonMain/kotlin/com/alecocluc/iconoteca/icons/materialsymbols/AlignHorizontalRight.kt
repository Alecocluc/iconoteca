package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignHorizontalRight: ImageVector
    get() {
        if (_AlignHorizontalRight != null) {
            return _AlignHorizontalRight!!
        }
        _AlignHorizontalRight = ImageVector.Builder(
            name = "AlignHorizontalRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(828.5f, 871.37f)
                quadTo(820f, 862.75f, 820f, 850f)
                lineTo(820f, 110f)
                quadTo(820f, 97.25f, 828.68f, 88.62f)
                quadTo(837.35f, 80f, 850.18f, 80f)
                quadTo(863f, 80f, 871.5f, 88.62f)
                quadTo(880f, 97.25f, 880f, 110f)
                lineTo(880f, 850f)
                quadTo(880f, 862.75f, 871.32f, 871.37f)
                quadTo(862.65f, 880f, 849.82f, 880f)
                quadTo(837f, 880f, 828.5f, 871.37f)
                close()
                moveTo(370f, 670f)
                quadTo(349.17f, 670f, 334.58f, 655.38f)
                quadTo(320f, 640.76f, 320f, 619.88f)
                quadTo(320f, 599f, 334.58f, 584.5f)
                quadTo(349.17f, 570f, 370f, 570f)
                lineTo(670f, 570f)
                quadTo(690.83f, 570f, 705.42f, 584.62f)
                quadTo(720f, 599.24f, 720f, 620.12f)
                quadTo(720f, 641f, 705.42f, 655.5f)
                quadTo(690.83f, 670f, 670f, 670f)
                lineTo(370f, 670f)
                close()
                moveTo(130f, 390f)
                quadTo(109.17f, 390f, 94.58f, 375.38f)
                quadTo(80f, 360.76f, 80f, 339.88f)
                quadTo(80f, 319f, 94.58f, 304.5f)
                quadTo(109.17f, 290f, 130f, 290f)
                lineTo(670f, 290f)
                quadTo(690.83f, 290f, 705.42f, 304.62f)
                quadTo(720f, 319.24f, 720f, 340.12f)
                quadTo(720f, 361f, 705.42f, 375.5f)
                quadTo(690.83f, 390f, 670f, 390f)
                lineTo(130f, 390f)
                close()
            }
        }.build()
        return _AlignHorizontalRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalRight: ImageVector? = null
