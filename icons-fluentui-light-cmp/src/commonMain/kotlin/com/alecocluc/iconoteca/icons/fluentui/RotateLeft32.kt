package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.RotateLeft32: ImageVector
    get() {
        if (_RotateLeft32 != null) {
            return _RotateLeft32!!
        }
        _RotateLeft32 = ImageVector.Builder(
            name = "RotateLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.71f, 8f)
                horizontalLineTo(23f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(23f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(8.7f)
                lineToRelative(4.15f, -4.15f)
                close()
                moveToRelative(-9.1f, 11.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.75f, 0.44f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(24.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, -0.94f)
                lineToRelative(-25f, -14f)
                close()
                moveTo(4f, 28f)
                verticalLineTo(15.35f)
                lineTo(26.58f, 28f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _RotateLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft32: ImageVector? = null
