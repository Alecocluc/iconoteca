package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenLock24: ImageVector
    get() {
        if (_DualScreenLock24 != null) {
            return _DualScreenLock24!!
        }
        _DualScreenLock24 = ImageVector.Builder(
            name = "DualScreenLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5f)
                verticalLineTo(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16.5f, 5f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 4.9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, 0f, -0.2f)
                close()
                moveTo(7.74f, 17.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(5f, -11.5f)
                horizontalLineToRelative(1.3f)
                curveToRelative(-0.02f, 0.16f, -0.04f, 0.33f, -0.04f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1.25f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(14f)
                horizontalLineTo(22f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.96f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 22f, 2f, 21.2f, 2f, 20.25f)
                verticalLineTo(7.75f)
                curveTo(2f, 6.78f, 2.78f, 6f, 3.75f, 6f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-1.5f, 1.5f)
                horizontalLineTo(3.76f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.13f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(3.5f, 10f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _DualScreenLock24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenLock24: ImageVector? = null
