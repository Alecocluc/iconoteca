package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headset48: ImageVector
    get() {
        if (_Headset48 != null) {
            return _Headset48!!
        }
        _Headset48 = ImageVector.Builder(
            name = "Headset48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 18f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 23f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5.25f)
                curveTo(29.01f, 20f, 28f, 21f, 28f, 22.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.5f)
                curveTo(36.1f, 32f, 38f, 30.1f, 38f, 27.75f)
                verticalLineTo(18f)
                arcToRelative(14f, 14f, 0f, true, false, -28f, 0f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 4.56f, 3.7f, 8.25f, 8.25f, 8.25f)
                horizontalLineToRelative(0.9f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-0.9f)
                arcTo(5.75f, 5.75f, 0f, false, true, 12.5f, 32f)
                verticalLineToRelative(-0.38f)
                curveToRelative(0.53f, 0.25f, 1.13f, 0.38f, 1.75f, 0.38f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, 4.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-3.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(22.5f)
                close()
                moveToRelative(9f, 16.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(9f, -16.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(30.5f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Headset48!!
    }

@Suppress("ObjectPropertyName")
private var _Headset48: ImageVector? = null
