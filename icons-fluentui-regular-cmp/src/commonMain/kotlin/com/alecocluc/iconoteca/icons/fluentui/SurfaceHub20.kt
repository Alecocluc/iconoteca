package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SurfaceHub20: ImageVector
    get() {
        if (_SurfaceHub20 != null) {
            return _SurfaceHub20!!
        }
        _SurfaceHub20 = ImageVector.Builder(
            name = "SurfaceHub20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.76f, 2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.45f)
                horizontalLineTo(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.55f)
                lineToRelative(-0.76f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.45f)
                horizontalLineToRelative(-0.66f)
                lineToRelative(0.91f, 6.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, 0.14f)
                lineTo(13.64f, 15f)
                horizontalLineToRelative(-2.28f)
                lineTo(11f, 17.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.14f)
                lineToRelative(0.34f, -2.43f)
                horizontalLineTo(7.36f)
                lineTo(7f, 17.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.14f)
                lineTo(6.92f, 11f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.55f)
                lineToRelative(0.76f, -8f)
                close()
                moveTo(7.51f, 14f)
                horizontalLineToRelative(2.98f)
                lineToRelative(0.43f, -3f)
                horizontalLineTo(7.93f)
                lineToRelative(-0.42f, 3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(1.98f)
                lineToRelative(-0.42f, -3f)
                horizontalLineToRelative(-1.14f)
                lineToRelative(-0.42f, 3f)
                close()
                moveToRelative(2.78f, -4f)
                lineToRelative(0.66f, -7f)
                horizontalLineTo(5.71f)
                lineToRelative(-0.66f, 7f)
                horizontalLineToRelative(9.24f)
                close()
            }
        }.build()
        return _SurfaceHub20!!
    }

@Suppress("ObjectPropertyName")
private var _SurfaceHub20: ImageVector? = null
