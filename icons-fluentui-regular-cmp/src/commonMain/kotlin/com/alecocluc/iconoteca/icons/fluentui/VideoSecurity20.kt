package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoSecurity20: ImageVector
    get() {
        if (_VideoSecurity20 != null) {
            return _VideoSecurity20!!
        }
        _VideoSecurity20 = ImageVector.Builder(
            name = "VideoSecurity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.9f)
                lineToRelative(3.25f, -1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.44f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.44f)
                lineTo(14f, 10.1f)
                verticalLineToRelative(0.9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(13f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(6f, 8f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 16f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-4f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveToRelative(10f, -4.96f)
                verticalLineToRelative(1.91f)
                lineToRelative(3f, 1.7f)
                verticalLineToRelative(-5.3f)
                lineToRelative(-3f, 1.69f)
                close()
            }
        }.build()
        return _VideoSecurity20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSecurity20: ImageVector? = null
