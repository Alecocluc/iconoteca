package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBackgroundEffect16: ImageVector
    get() {
        if (_VideoBackgroundEffect16 != null) {
            return _VideoBackgroundEffect16!!
        }
        _VideoBackgroundEffect16 = ImageVector.Builder(
            name = "VideoBackgroundEffect16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.3f, 3f)
                horizontalLineToRelative(1.4f)
                lineTo(1f, 6.7f)
                verticalLineTo(5.3f)
                lineTo(3.3f, 3f)
                close()
                moveTo(1f, 8.8f)
                verticalLineToRelative(1.4f)
                lineToRelative(4.15f, -4.14f)
                arcToRelative(3f, 3f, 0f, false, true, 1.9f, -1.9f)
                lineTo(8.22f, 3f)
                horizontalLineTo(6.79f)
                lineTo(1f, 8.8f)
                close()
                moveToRelative(4.2f, -0.71f)
                lineTo(1.1f, 12.2f)
                curveToRelative(0.12f, 0.32f, 0.38f, 0.58f, 0.7f, 0.7f)
                lineToRelative(2.24f, -2.23f)
                arcToRelative(2f, 2f, 0f, false, true, 1.65f, -1.65f)
                lineToRelative(0.06f, -0.06f)
                arcToRelative(3f, 3f, 0f, false, true, -0.54f, -0.88f)
                close()
                moveToRelative(6.52f, 1.9f)
                curveToRelative(-0.17f, -0.3f, -0.41f, -0.54f, -0.7f, -0.71f)
                lineTo(15f, 5.29f)
                verticalLineToRelative(1.42f)
                lineToRelative(-3.28f, 3.27f)
                close()
                moveTo(12f, 13f)
                horizontalLineToRelative(0.2f)
                lineToRelative(2.8f, -2.8f)
                verticalLineTo(8.8f)
                lineToRelative(-3f, 3f)
                verticalLineTo(13f)
                close()
                moveTo(9.97f, 4.74f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -0.54f)
                lineToRelative(1.2f, -1.2f)
                horizontalLineToRelative(1.42f)
                lineTo(9.97f, 4.74f)
                close()
                moveToRelative(1.02f, 2.47f)
                arcToRelative(3f, 3f, 0f, false, false, -0.17f, -1.24f)
                lineTo(13.79f, 3f)
                curveToRelative(0.38f, 0.01f, 0.72f, 0.2f, 0.94f, 0.48f)
                lineTo(11f, 7.2f)
                close()
                moveTo(8f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _VideoBackgroundEffect16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBackgroundEffect16: ImageVector? = null
