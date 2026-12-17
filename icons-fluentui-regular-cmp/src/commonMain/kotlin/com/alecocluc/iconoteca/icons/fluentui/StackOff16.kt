package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackOff16: ImageVector
    get() {
        if (_StackOff16 != null) {
            return _StackOff16!!
        }
        _StackOff16 = ImageVector.Builder(
            name = "StackOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.44f, 13.15f)
                lineToRelative(1.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.45f, 0.45f)
                curveToRelative(-0.37f, 0.28f, -0.6f, 0.71f, -0.6f, 1.2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6.8f)
                lineToRelative(0.9f, 0.9f)
                curveToRelative(-0.23f, 0.07f, -0.46f, 0.1f, -0.7f, 0.1f)
                horizontalLineTo(3.08f)
                curveToRelative(0.21f, 0.58f, 0.77f, 1f, 1.42f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.52f, 0f, 1.02f, -0.12f, 1.47f, -0.32f)
                lineToRelative(0.74f, 0.74f)
                curveToRelative(-0.65f, 0.37f, -1.4f, 0.58f, -2.21f, 0.58f)
                horizontalLineTo(5.08f)
                curveToRelative(0.21f, 0.58f, 0.77f, 1f, 1.42f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(1.08f, 0f, 2.09f, -0.31f, 2.94f, -0.85f)
                close()
                moveTo(8.3f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.21f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineTo(8.3f, 9f)
                close()
                moveTo(10f, 3.5f)
                verticalLineToRelative(4.38f)
                lineToRelative(0.96f, 0.96f)
                curveToRelative(0.03f, -0.1f, 0.04f, -0.22f, 0.04f, -0.34f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(4.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(9.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(1.74f, 6.12f)
                lineToRelative(0.73f, 0.73f)
                curveToRelative(0.34f, -0.54f, 0.53f, -1.17f, 0.53f, -1.85f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.4f, -0.1f, 0.78f, -0.26f, 1.12f)
                close()
                moveToRelative(1.45f, 1.45f)
                lineToRelative(0.72f, 0.72f)
                arcTo(5.48f, 5.48f, 0f, false, false, 15f, 8.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.96f, -0.3f, 1.84f, -0.8f, 2.57f)
                close()
            }
        }.build()
        return _StackOff16!!
    }

@Suppress("ObjectPropertyName")
private var _StackOff16: ImageVector? = null
