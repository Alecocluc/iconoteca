package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarLineHorizontal316: ImageVector
    get() {
        if (_StarLineHorizontal316 != null) {
            return _StarLineHorizontal316!!
        }
        _StarLineHorizontal316 = ImageVector.Builder(
            name = "StarLineHorizontal316",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.6f, 0f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(0.48f, 0.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.47f, -1.26f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.43f, 0.1f)
                lineToRelative(-2.9f, 1.53f)
                lineToRelative(0.55f, -3.24f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, -0.8f)
                lineToRelative(-2.35f, -2.3f)
                lineToRelative(3.25f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.68f, -0.5f)
                lineTo(8f, 2.73f)
                lineToRelative(0.73f, 1.48f)
                curveToRelative(0.23f, -0.13f, 0.49f, -0.21f, 0.77f, -0.21f)
                horizontalLineToRelative(0.24f)
                lineToRelative(-0.93f, -1.9f)
                close()
                moveTo(9.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _StarLineHorizontal316!!
    }

@Suppress("ObjectPropertyName")
private var _StarLineHorizontal316: ImageVector? = null
