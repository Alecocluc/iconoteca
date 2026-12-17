package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSync20: ImageVector
    get() {
        if (_VideoSync20 != null) {
            return _VideoSync20!!
        }
        _VideoSync20 = ImageVector.Builder(
            name = "VideoSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 4f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 8.8f, 5.73f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 13.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(1f, 1.43f)
                verticalLineToRelative(4.15f)
                lineToRelative(2.76f, 2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, -0.57f)
                verticalLineTo(6.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.23f, -0.57f)
                lineTo(14f, 7.93f)
                close()
                moveTo(1f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -2.38f, 0.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcTo(3f, 3f, 0f, false, true, 7f, 12.15f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcTo(3f, 3f, 0f, false, true, 4f, 16.85f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.38f, -0.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _VideoSync20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSync20: ImageVector? = null
