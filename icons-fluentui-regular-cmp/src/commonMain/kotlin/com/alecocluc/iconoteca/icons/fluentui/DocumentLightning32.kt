package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLightning32: ImageVector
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
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.12f, -0.26f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(10.98f)
                lineToRelative(-2.07f, 2f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(10.83f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.12f)
                lineTo(20.3f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 18.17f, 2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(16.59f, 8f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.41f)
                lineTo(24.59f, 10f)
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
