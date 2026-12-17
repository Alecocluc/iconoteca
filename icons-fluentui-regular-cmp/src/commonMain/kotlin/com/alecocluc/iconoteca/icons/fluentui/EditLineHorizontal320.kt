package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditLineHorizontal320: ImageVector
    get() {
        if (_EditLineHorizontal320 != null) {
            return _EditLineHorizontal320!!
        }
        _EditLineHorizontal320 = ImageVector.Builder(
            name = "EditLineHorizontal320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-9.35f, 9.36f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.57f, -1.23f, 0.68f)
                lineToRelative(-3.93f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.88f, -3.95f)
                curveToRelative(0.1f, -0.45f, 0.33f, -0.86f, 0.66f, -1.2f)
                lineToRelative(9.37f, -9.37f)
                close()
                moveToRelative(3.54f, 0.75f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, -2.83f, -0.04f)
                lineToRelative(-0.67f, 0.67f)
                lineToRelative(2.8f, 2.8f)
                lineToRelative(0.66f, -0.68f)
                curveToRelative(0.76f, -0.75f, 0.77f, -1.98f, 0.04f, -2.75f)
                close()
                moveToRelative(-1.42f, 4.13f)
                lineToRelative(-2.79f, -2.8f)
                lineToRelative(-8f, 8f)
                curveToRelative(-0.19f, 0.2f, -0.32f, 0.44f, -0.38f, 0.7f)
                lineToRelative(-0.71f, 3.2f)
                lineToRelative(3.16f, -0.71f)
                curveToRelative(0.28f, -0.06f, 0.54f, -0.2f, 0.74f, -0.4f)
                lineToRelative(7.98f, -7.99f)
                close()
                moveTo(2.5f, 3f)
                horizontalLineToRelative(8.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(5.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(2.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _EditLineHorizontal320!!
    }

@Suppress("ObjectPropertyName")
private var _EditLineHorizontal320: ImageVector? = null
