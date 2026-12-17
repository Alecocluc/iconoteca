package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoChat28: ImageVector
    get() {
        if (_VideoChat28 != null) {
            return _VideoChat28!!
        }
        _VideoChat28 = ImageVector.Builder(
            name = "VideoChat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 9.75f)
                verticalLineToRelative(4.66f)
                curveToRelative(0.44f, -0.48f, 0.95f, -0.9f, 1.5f, -1.25f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-0.31f)
                curveToRelative(-0.07f, 0.52f, -0.2f, 1.02f, -0.36f, 1.5f)
                horizontalLineToRelative(0.67f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19f, 18.25f)
                verticalLineToRelative(-0.5f)
                lineToRelative(4.25f, 2.93f)
                curveToRelative(1.16f, 0.8f, 2.75f, -0.03f, 2.75f, -1.44f)
                verticalLineTo(8.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(19f, 10.25f)
                verticalLineToRelative(-0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15.25f, 6f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(19f, 12.07f)
                lineToRelative(5.1f, -3.52f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.31f, -0.4f, 0.2f)
                lineTo(19f, 15.92f)
                verticalLineToRelative(-3.85f)
                close()
                moveToRelative(-5f, 7.43f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.64f, 5.69f)
                lineToRelative(-2.72f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.8f, -2.71f)
                arcTo(6.5f, 6.5f, 0f, true, true, 14f, 19.5f)
                close()
                moveTo(5f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _VideoChat28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat28: ImageVector? = null
