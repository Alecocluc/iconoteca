package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudWords32: ImageVector
    get() {
        if (_CloudWords32 != null) {
            return _CloudWords32!!
        }
        _CloudWords32 = ImageVector.Builder(
            name = "CloudWords32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(13f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(16f, 6f)
                arcToRelative(7.64f, 7.64f, 0f, false, false, -6.15f, 2.74f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, -1.8f, 4.3f)
                curveTo(3.94f, 13.48f, 2f, 16.65f, 2f, 19f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, 1.37f, 3.9f)
                curveTo(4.48f, 24.19f, 6.3f, 25f, 9f, 25f)
                horizontalLineToRelative(14f)
                curveToRelative(2.15f, 0f, 3.92f, -0.52f, 5.16f, -1.6f)
                arcTo(5.61f, 5.61f, 0f, false, false, 30f, 19f)
                curveToRelative(0f, -1.89f, -0.94f, -3.41f, -2.26f, -4.44f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, -3.78f, -1.5f)
                arcToRelative(7.46f, 7.46f, 0f, false, false, -2.7f, -5.2f)
                arcTo(8.46f, 8.46f, 0f, false, false, 16f, 6f)
                close()
                moveToRelative(-6f, 8f)
                curveToRelative(0f, -1.3f, 0.44f, -2.82f, 1.4f, -4f)
                curveToRelative(0.93f, -1.13f, 2.4f, -2f, 4.6f, -2f)
                curveToRelative(1.3f, 0f, 2.82f, 0.44f, 4f, 1.4f)
                curveToRelative(1.13f, 0.93f, 2f, 2.4f, 2f, 4.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.3f, 0f, 2.58f, 0.42f, 3.51f, 1.15f)
                arcTo(3.55f, 3.55f, 0f, false, true, 28f, 19f)
                curveToRelative(0f, 1.3f, -0.42f, 2.25f, -1.16f, 2.89f)
                curveToRelative(-0.76f, 0.66f, -1.99f, 1.11f, -3.84f, 1.11f)
                horizontalLineTo(9f)
                curveToRelative(-2.3f, 0f, -3.48f, -0.68f, -4.12f, -1.4f)
                arcTo(3.91f, 3.91f, 0f, false, true, 4f, 19f)
                curveToRelative(0f, -1.47f, 1.38f, -4f, 5f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
        }.build()
        return _CloudWords32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords32: ImageVector? = null
