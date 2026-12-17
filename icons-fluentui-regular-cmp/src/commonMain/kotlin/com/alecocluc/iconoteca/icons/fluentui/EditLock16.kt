package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditLock16: ImageVector
    get() {
        if (_EditLock16 != null) {
            return _EditLock16!!
        }
        _EditLock16 = ImageVector.Builder(
            name = "EditLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.24f, 1.76f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, 0f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.51f, -0.14f, 0.98f, -0.4f, 1.35f, -0.78f)
                lineToRelative(0.64f, -0.63f)
                verticalLineToRelative(-1.42f)
                lineToRelative(-1.34f, 1.35f)
                curveToRelative(-0.25f, 0.24f, -0.56f, 0.42f, -0.9f, 0.5f)
                lineToRelative(-2.57f, 0.67f)
                lineToRelative(0.66f, -2.57f)
                curveToRelative(0.09f, -0.34f, 0.27f, -0.65f, 0.51f, -0.9f)
                lineToRelative(6.39f, -6.38f)
                lineToRelative(1.11f, 1.1f)
                arcToRelative(3.01f, 3.01f, 0f, false, true, 1.46f, 0.05f)
                lineToRelative(-1.86f, -1.86f)
                lineToRelative(0.78f, -0.78f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.29f, 2.3f)
                lineToRelative(-0.6f, 0.6f)
                curveToRelative(0.3f, 0.15f, 0.57f, 0.37f, 0.8f, 0.61f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.72f)
                close()
                moveTo(9.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _EditLock16!!
    }

@Suppress("ObjectPropertyName")
private var _EditLock16: ImageVector? = null
