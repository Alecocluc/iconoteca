package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentTarget32: ImageVector
    get() {
        if (_DocumentTarget32 != null) {
            return _DocumentTarget32!!
        }
        _DocumentTarget32 = ImageVector.Builder(
            name = "DocumentTarget32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(12.44f)
                curveToRelative(0.32f, -0.19f, 0.65f, -0.35f, 1f, -0.48f)
                curveToRelative(0.01f, -0.8f, 0.4f, -1.51f, 1f, -1.96f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(13.86f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, -2.76f, 2f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(10.83f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.12f)
                lineTo(20.3f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 18.17f, 2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(16.59f, 8f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.41f)
                lineTo(24.59f, 10f)
                close()
                moveTo(9.5f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.4f, 4.4f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.4f, 4.4f)
                verticalLineTo(30f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.4f, -4.4f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.4f, -4.4f)
                verticalLineTo(17f)
                close()
                moveTo(5f, 23.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _DocumentTarget32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget32: ImageVector? = null
