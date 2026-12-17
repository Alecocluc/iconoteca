package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Medal16: ImageVector
    get() {
        if (_Medal16 != null) {
            return _Medal16!!
        }
        _Medal16 = ImageVector.Builder(
            name = "Medal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.87f, 1f)
                curveToRelative(0.88f, 0f, 1.69f, 0.46f, 2.14f, 1.21f)
                lineToRelative(0.63f, 1.06f)
                curveToRelative(0.24f, 0.39f, 0.36f, 0.83f, 0.36f, 1.28f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.49f, -0.15f, 0.97f, -0.42f, 1.38f)
                lineToRelative(-2.52f, 3.78f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -6.12f, 0f)
                lineTo(2.42f, 6.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 4.64f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.45f, 0.12f, -0.9f, 0.36f, -1.28f)
                lineToRelative(0.63f, -1.06f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.13f, 1f)
                horizontalLineToRelative(5.74f)
                close()
                moveTo(8f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4.04f, 2.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.2f, 0.25f)
                lineToRelative(-0.63f, 1.05f)
                curveToRelative(-0.14f, 0.24f, -0.21f, 0.5f, -0.21f, 0.77f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.3f, 0.09f, 0.58f, 0.25f, 0.83f)
                lineToRelative(2.33f, 3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.56f, -0.87f)
                lineTo(4.3f, 3.87f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -0.27f, -1.4f)
                close()
                moveToRelative(7.92f, 0f)
                arcToRelative(1.85f, 1.85f, 0f, false, true, -0.27f, 1.39f)
                lineTo(8.86f, 8.1f)
                curveToRelative(0.6f, 0.15f, 1.13f, 0.45f, 1.56f, 0.86f)
                lineToRelative(2.33f, -3.5f)
                curveToRelative(0.16f, -0.24f, 0.25f, -0.53f, 0.25f, -0.83f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.27f, -0.07f, -0.53f, -0.21f, -0.77f)
                lineToRelative(-0.64f, -1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.19f, -0.25f)
                close()
                moveTo(8f, 7.6f)
                lineTo(9.73f, 5f)
                horizontalLineTo(6.27f)
                lineTo(8f, 7.6f)
                close()
                moveTo(5.84f, 2f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.7f, 1.31f)
                lineTo(5.6f, 4f)
                horizontalLineToRelative(4.8f)
                lineToRelative(0.46f, -0.69f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.7f, -1.31f)
                horizontalLineTo(5.84f)
                close()
            }
        }.build()
        return _Medal16!!
    }

@Suppress("ObjectPropertyName")
private var _Medal16: ImageVector? = null
