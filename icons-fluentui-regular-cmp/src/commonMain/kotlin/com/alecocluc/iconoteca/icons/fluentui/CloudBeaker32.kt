package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker32: ImageVector
    get() {
        if (_CloudBeaker32 != null) {
            return _CloudBeaker32!!
        }
        _CloudBeaker32 = ImageVector.Builder(
            name = "CloudBeaker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 14f)
                curveToRelative(0f, -1.3f, 0.44f, -2.82f, 1.4f, -4f)
                curveToRelative(0.93f, -1.13f, 2.4f, -2f, 4.6f, -2f)
                curveToRelative(1.3f, 0f, 2.82f, 0.44f, 4f, 1.4f)
                curveToRelative(0.85f, 0.7f, 1.56f, 1.7f, 1.85f, 3.1f)
                horizontalLineToRelative(2.03f)
                arcToRelative(7.38f, 7.38f, 0f, false, false, -2.62f, -4.65f)
                arcTo(8.46f, 8.46f, 0f, false, false, 16f, 6f)
                arcToRelative(7.64f, 7.64f, 0f, false, false, -6.15f, 2.74f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, -1.8f, 4.3f)
                curveTo(3.94f, 13.48f, 2f, 16.65f, 2f, 19f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, 1.37f, 3.9f)
                curveTo(4.48f, 24.19f, 6.3f, 25f, 9f, 25f)
                horizontalLineToRelative(9.12f)
                lineToRelative(1.21f, -2f)
                horizontalLineTo(9f)
                curveToRelative(-2.3f, 0f, -3.48f, -0.68f, -4.12f, -1.4f)
                arcTo(3.91f, 3.91f, 0f, false, true, 4f, 19f)
                curveToRelative(0f, -1.47f, 1.38f, -4f, 5f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(10f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.66f)
                arcToRelative(3f, 3f, 0f, false, false, 0.44f, 1.56f)
                lineToRelative(0.47f, 0.78f)
                horizontalLineToRelative(-7.82f)
                lineToRelative(0.47f, -0.78f)
                arcToRelative(3f, 3f, 0f, false, false, 0.44f, -1.56f)
                verticalLineTo(16f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0.18f, 9.5f)
                lineToRelative(-0.89f, 1.46f)
                arcTo(2f, 2f, 0f, false, false, 21f, 29f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.7f, -3.04f)
                lineToRelative(-0.88f, -1.46f)
                horizontalLineToRelative(-9.64f)
                close()
            }
        }.build()
        return _CloudBeaker32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker32: ImageVector? = null
