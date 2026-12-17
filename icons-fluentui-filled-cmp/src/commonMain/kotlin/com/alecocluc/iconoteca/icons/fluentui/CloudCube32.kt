package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudCube32: ImageVector
    get() {
        if (_CloudCube32 != null) {
            return _CloudCube32!!
        }
        _CloudCube32 = ImageVector.Builder(
            name = "CloudCube32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13.64f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.5f, 0.2f)
                lineToRelative(-5f, 2.35f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2f, 3.17f)
                verticalLineTo(25f)
                horizontalLineTo(9f)
                curveToRelative(-2.7f, 0f, -4.52f, -0.82f, -5.63f, -2.1f)
                arcTo(5.9f, 5.9f, 0f, false, true, 2f, 19f)
                curveToRelative(0f, -2.36f, 1.93f, -5.53f, 6.06f, -5.95f)
                arcToRelative(8f, 8f, 0f, false, true, 15.93f, 0.6f)
                close()
                moveToRelative(6f, 12f)
                verticalLineToRelative(-6.28f)
                arcToRelative(2f, 2f, 0f, false, false, -1.15f, -1.81f)
                lineToRelative(-5f, -2.36f)
                arcToRelative(2f, 2f, 0f, false, false, -1.7f, 0f)
                lineToRelative(-5f, 2.36f)
                arcToRelative(2f, 2f, 0f, false, false, -1.15f, 1.8f)
                verticalLineToRelative(6.3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.15f, 1.8f)
                lineToRelative(5f, 2.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.7f, 0f)
                lineToRelative(5f, -2.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.15f, -1.8f)
                close()
                moveToRelative(-11.93f, -6.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -0.36f)
                lineTo(23f, 20.93f)
                lineToRelative(3.93f, -1.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.64f, 1.36f)
                lineToRelative(-3.82f, 1.8f)
                verticalLineToRelative(4.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4.02f)
                lineToRelative(-3.82f, -1.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.36f, -1f)
                close()
            }
        }.build()
        return _CloudCube32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube32: ImageVector? = null
