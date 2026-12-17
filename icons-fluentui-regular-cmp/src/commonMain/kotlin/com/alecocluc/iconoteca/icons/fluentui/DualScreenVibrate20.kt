package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenVibrate20: ImageVector
    get() {
        if (_DualScreenVibrate20 != null) {
            return _DualScreenVibrate20!!
        }
        _DualScreenVibrate20 = ImageVector.Builder(
            name = "DualScreenVibrate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveTo(6f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(8f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                close()
                moveToRelative(4.5f, 7f)
                verticalLineTo(6f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(1f, -1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-4f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(1.88f, 6.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.37f)
                lineToRelative(0.41f, 1.64f)
                curveToRelative(0.1f, 0.35f, 0.05f, 0.71f, -0.1f, 1.03f)
                lineToRelative(-0.62f, 1.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.44f)
                lineToRelative(0.78f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, 0.44f)
                lineToRelative(-0.77f, -1.55f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.34f)
                lineToRelative(0.6f, -1.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.35f)
                lineToRelative(-0.4f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, -0.6f)
                close()
                moveToRelative(16.6f, 0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.97f, 0.24f)
                lineToRelative(0.41f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, 0.35f)
                lineToRelative(-0.61f, 1.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1.34f)
                lineToRelative(0.77f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, -0.44f)
                lineToRelative(-0.78f, -1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.44f)
                lineToRelative(0.61f, -1.23f)
                curveToRelative(0.16f, -0.32f, 0.2f, -0.68f, 0.11f, -1.03f)
                lineToRelative(-0.4f, -1.64f)
                close()
            }
        }.build()
        return _DualScreenVibrate20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenVibrate20: ImageVector? = null
