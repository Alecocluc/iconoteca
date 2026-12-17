package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.71f, 189.19f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-9.94f, 9.94f)
                arcToRelative(52f, 52f, 0f, false, true, -73.56f, -73.56f)
                lineToRelative(24.12f, -24.12f)
                arcToRelative(52f, 52f, 0f, false, true, 71.32f, -2.1f)
                arcToRelative(4f, 4f, 0f, true, true, -5.32f, 6f)
                arcTo(44f, 44f, 0f, false, false, 81f, 112.77f)
                lineTo(56.87f, 136.89f)
                arcToRelative(44f, 44f, 0f, false, false, 62.24f, 62.24f)
                lineToRelative(9.94f, -9.94f)
                arcTo(4f, 4f, 0f, false, true, 134.71f, 189.19f)
                close()
                moveToRelative(70.08f, -138f)
                arcToRelative(52.07f, 52.07f, 0f, false, false, -73.56f, 0f)
                lineToRelative(-9.94f, 9.94f)
                arcTo(4f, 4f, 0f, true, false, 127f, 66.81f)
                lineToRelative(9.94f, -9.94f)
                arcToRelative(44f, 44f, 0f, false, true, 62.24f, 62.24f)
                lineTo(175f, 143.23f)
                arcTo(44f, 44f, 0f, false, true, 114.67f, 145f)
                arcToRelative(4f, 4f, 0f, true, false, -5.32f, 6f)
                arcToRelative(52f, 52f, 0f, false, false, 71.32f, -2.1f)
                lineToRelative(24.12f, -24.12f)
                arcTo(52.07f, 52.07f, 0f, false, false, 204.79f, 51.21f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
