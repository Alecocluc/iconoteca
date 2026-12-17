package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RectangleAdd: ImageVector
    get() {
        if (_RectangleAdd != null) {
            return _RectangleAdd!!
        }
        _RectangleAdd = ImageVector.Builder(
            name = "RectangleAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(450f, 510f)
                lineTo(450f, 600f)
                quadTo(450f, 612.75f, 458.68f, 621.37f)
                quadTo(467.35f, 630f, 480.18f, 630f)
                quadTo(493f, 630f, 501.5f, 621.37f)
                quadTo(510f, 612.75f, 510f, 600f)
                lineTo(510f, 510f)
                lineTo(600f, 510f)
                quadTo(612.75f, 510f, 621.38f, 501.32f)
                quadTo(630f, 492.65f, 630f, 479.82f)
                quadTo(630f, 467f, 621.38f, 458.5f)
                quadTo(612.75f, 450f, 600f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 360f)
                quadTo(510f, 347.25f, 501.32f, 338.62f)
                quadTo(492.65f, 330f, 479.82f, 330f)
                quadTo(467f, 330f, 458.5f, 338.62f)
                quadTo(450f, 347.25f, 450f, 360f)
                lineTo(450f, 450f)
                lineTo(360f, 450f)
                quadTo(347.25f, 450f, 338.63f, 458.68f)
                quadTo(330f, 467.35f, 330f, 480.18f)
                quadTo(330f, 493f, 338.63f, 501.5f)
                quadTo(347.25f, 510f, 360f, 510f)
                lineTo(450f, 510f)
                close()
            }
        }.build()
        return _RectangleAdd!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleAdd: ImageVector? = null
