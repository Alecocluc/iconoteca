package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldAdd16: ImageVector
    get() {
        if (_ShieldAdd16 != null) {
            return _ShieldAdd16!!
        }
        _ShieldAdd16 = ImageVector.Builder(
            name = "ShieldAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineToRelative(-0.22f)
                arcToRelative(6.64f, 6.64f, 0f, false, true, -4f, -1.8f)
                arcToRelative(6.65f, 6.65f, 0f, false, true, -4f, 1.8f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 1.43f, 0.36f, 2.56f, 1.02f, 3.44f)
                curveToRelative(0.05f, 0.66f, 0.22f, 1.29f, 0.48f, 1.86f)
                curveTo(3.84f, 11.6f, 3f, 9.81f, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _ShieldAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldAdd16: ImageVector? = null
