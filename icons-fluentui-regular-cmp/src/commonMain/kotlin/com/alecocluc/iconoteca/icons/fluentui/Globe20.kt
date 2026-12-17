package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe20: ImageVector
    get() {
        if (_Globe20 != null) {
            return _Globe20!!
        }
        _Globe20 = ImageVector.Builder(
            name = "Globe20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0f, -15f)
                curveToRelative(0.66f, 0f, 1.4f, 0.59f, 2.02f, 1.9f)
                curveToRelative(0.22f, 0.47f, 0.4f, 1.01f, 0.56f, 1.6f)
                horizontalLineTo(7.42f)
                curveToRelative(0.15f, -0.59f, 0.34f, -1.13f, 0.56f, -1.6f)
                curveTo(8.59f, 3.6f, 9.34f, 3f, 10f, 3f)
                close()
                moveTo(7.07f, 4.49f)
                curveToRelative(-0.27f, 0.59f, -0.5f, 1.27f, -0.68f, 2.01f)
                horizontalLineTo(3.94f)
                arcTo(7.02f, 7.02f, 0f, false, true, 7.7f, 3.38f)
                curveToRelative(-0.24f, 0.33f, -0.45f, 0.7f, -0.64f, 1.1f)
                close()
                moveTo(6.2f, 7.5f)
                arcToRelative(15.97f, 15.97f, 0f, false, false, 0f, 5f)
                horizontalLineTo(3.46f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(2.73f)
                close()
                moveToRelative(0.2f, 6f)
                curveToRelative(0.17f, 0.74f, 0.4f, 1.42f, 0.68f, 2.01f)
                curveToRelative(0.19f, 0.4f, 0.4f, 0.78f, 0.64f, 1.1f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, -3.77f, -3.11f)
                horizontalLineToRelative(2.45f)
                close()
                moveToRelative(1.03f, 0f)
                horizontalLineToRelative(5.16f)
                arcToRelative(9.25f, 9.25f, 0f, false, true, -0.56f, 1.6f)
                curveTo(11.41f, 16.4f, 10.66f, 17f, 10f, 17f)
                curveToRelative(-0.66f, 0f, -1.4f, -0.59f, -2.02f, -1.9f)
                curveToRelative(-0.22f, -0.47f, -0.4f, -1.01f, -0.56f, -1.6f)
                close()
                moveToRelative(5.37f, -1f)
                horizontalLineTo(7.21f)
                arcToRelative(14.87f, 14.87f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(5.58f)
                arcToRelative(14.86f, 14.86f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(0.82f, 1f)
                horizontalLineToRelative(2.45f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, -3.77f, 3.12f)
                curveToRelative(0.24f, -0.33f, 0.45f, -0.7f, 0.64f, -1.1f)
                curveToRelative(0.27f, -0.6f, 0.5f, -1.28f, 0.68f, -2.02f)
                close()
                moveToRelative(2.93f, -1f)
                horizontalLineToRelative(-2.73f)
                arcToRelative(15.97f, 15.97f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(2.73f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(-4.25f, -9.12f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, 3.77f, 3.12f)
                horizontalLineToRelative(-2.45f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -0.68f, -2.01f)
                curveToRelative(-0.19f, -0.4f, -0.4f, -0.78f, -0.64f, -1.1f)
                close()
            }
        }.build()
        return _Globe20!!
    }

@Suppress("ObjectPropertyName")
private var _Globe20: ImageVector? = null
