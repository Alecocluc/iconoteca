package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DocumentLightning32: ImageVector
    get() {
        if (_DocumentLightning32 != null) {
            return _DocumentLightning32!!
        }
        _DocumentLightning32 = ImageVector.Builder(
            name = "DocumentLightning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.94f)
                lineToRelative(-1.03f, 1f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12.54f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.13f)
                lineTo(18.6f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 16.46f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8.76f)
                curveToRelative(0.3f, -0.15f, 0.65f, -0.24f, 1f, -0.26f)
                verticalLineTo(5f)
                close()
                moveToRelative(19.93f, 7f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.07f)
                arcToRelative(2f, 2f, 0f, false, true, 0.88f, 0.52f)
                lineToRelative(7.53f, 7.53f)
                arcToRelative(2f, 2f, 0f, false, true, 0.52f, 0.88f)
                close()
                moveTo(6.12f, 15f)
                horizontalLineToRelative(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.76f)
                lineTo(11.75f, 21f)
                horizontalLineToRelative(2.49f)
                curveToRelative(0.67f, 0f, 1f, 0.82f, 0.52f, 1.29f)
                lineToRelative(-8.75f, 8.43f)
                curveToRelative(-0.76f, 0.73f, -1.98f, -0.06f, -1.64f, -1.05f)
                lineTo(6f, 25f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.08f)
                lineToRelative(4.14f, -8.36f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -0.56f)
                close()
            }
        }.build()
        return _DocumentLightning32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLightning32: ImageVector? = null
