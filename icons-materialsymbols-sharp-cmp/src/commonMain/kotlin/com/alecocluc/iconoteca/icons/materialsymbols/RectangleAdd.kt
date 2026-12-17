package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RectangleAdd: ImageVector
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
                moveTo(450f, 630f)
                lineTo(510f, 630f)
                lineTo(510f, 510f)
                lineTo(630f, 510f)
                lineTo(630f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 330f)
                lineTo(450f, 330f)
                lineTo(450f, 450f)
                lineTo(330f, 450f)
                lineTo(330f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 630f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
            }
        }.build()
        return _RectangleAdd!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleAdd: ImageVector? = null
