package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTag48: ImageVector
    get() {
        if (_PersonTag48 != null) {
            return _PersonTag48!!
        }
        _PersonTag48 = ImageVector.Builder(
            name = "PersonTag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 14f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(10f, -7.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
                moveTo(3f, 32.25f)
                curveTo(3f, 29.9f, 4.9f, 28f, 7.25f, 28f)
                horizontalLineTo(22f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(7.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(33f)
                curveToRelative(0f, 2.74f, 1.36f, 4.8f, 3.72f, 6.24f)
                curveToRelative(2.41f, 1.47f, 5.85f, 2.26f, 9.78f, 2.26f)
                curveToRelative(2.39f, 0f, 4.59f, -0.29f, 6.5f, -0.85f)
                lineToRelative(1.97f, 1.98f)
                curveToRelative(-2.5f, 0.93f, -5.4f, 1.37f, -8.47f, 1.37f)
                curveToRelative(-4.21f, 0f, -8.15f, -0.84f, -11.08f, -2.62f)
                curveTo(4.94f, 39.57f, 3f, 36.76f, 3f, 33f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(24f, 28f)
                verticalLineToRelative(6.66f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.84f)
                lineToRelative(7.32f, 7.32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.67f, 0f)
                lineToRelative(6.67f, -6.67f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.67f)
                lineToRelative(-7.32f, -7.32f)
                arcTo(4f, 4f, 0f, false, false, 34.67f, 24f)
                horizontalLineToRelative(-6.66f)
                arcTo(4f, 4f, 0f, false, false, 24f, 28f)
                close()
                moveTo(29.5f, 31f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _PersonTag48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag48: ImageVector? = null
