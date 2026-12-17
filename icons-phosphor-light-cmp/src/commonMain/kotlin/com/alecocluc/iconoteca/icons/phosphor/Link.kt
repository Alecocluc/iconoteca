package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Link: ImageVector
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
                moveTo(136.13f, 187.77f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.49f)
                lineToRelative(-9.95f, 9.94f)
                arcTo(54f, 54f, 0f, false, true, 49.8f, 129.82f)
                lineTo(73.91f, 105.7f)
                arcTo(54f, 54f, 0f, false, true, 148f, 103.51f)
                arcToRelative(6f, 6f, 0f, true, true, -8f, 9f)
                arcToRelative(42f, 42f, 0f, false, false, -57.6f, 1.71f)
                lineTo(58.28f, 138.3f)
                arcToRelative(42f, 42f, 0f, false, false, 59.42f, 59.42f)
                lineToRelative(9.94f, -9.95f)
                arcTo(6f, 6f, 0f, false, true, 136.13f, 187.77f)
                close()
                moveToRelative(70.07f, -138f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, -76.38f, 0f)
                lineToRelative(-9.95f, 9.94f)
                arcToRelative(6f, 6f, 0f, false, false, 8.49f, 8.49f)
                lineToRelative(9.94f, -10f)
                arcToRelative(42f, 42f, 0f, false, true, 59.42f, 59.42f)
                lineTo(173.6f, 141.81f)
                arcToRelative(42f, 42f, 0f, false, true, -57.6f, 1.71f)
                arcToRelative(6f, 6f, 0f, true, false, -8f, 9f)
                arcToRelative(54f, 54f, 0f, false, false, 74.07f, -2.19f)
                lineToRelative(24.11f, -24.12f)
                arcTo(54f, 54f, 0f, false, false, 206.2f, 49.8f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
