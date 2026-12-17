package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoChat24: ImageVector
    get() {
        if (_VideoChat24 != null) {
            return _VideoChat24!!
        }
        _VideoChat24 = ImageVector.Builder(
            name = "VideoChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineToRelative(3.56f)
                curveToRelative(0.44f, -0.43f, 0.95f, -0.79f, 1.5f, -1.08f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.9f, -0.69f, 1.65f, -1.57f, 1.74f)
                arcTo(6.45f, 6.45f, 0f, false, true, 12.5f, 19f)
                horizontalLineToRelative(0.24f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-0.31f)
                lineToRelative(3.26f, 2.25f)
                curveToRelative(1.16f, 0.8f, 2.74f, -0.03f, 2.74f, -1.44f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.74f, -1.44f)
                lineTo(16f, 8.56f)
                verticalLineToRelative(-0.31f)
                curveTo(16f, 6.45f, 14.54f, 5f, 12.75f, 5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(16f, 10.38f)
                lineToRelative(4.11f, -2.83f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(16f, 13.62f)
                verticalLineToRelative(-3.24f)
                close()
                moveTo(6.5f, 22f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -4.81f, -2.83f)
                lineToRelative(-0.67f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(2.18f, -0.67f)
                curveToRelative(0.8f, 0.44f, 1.7f, 0.7f, 2.67f, 0.7f)
                close()
                moveToRelative(-2f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _VideoChat24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat24: ImageVector? = null
