package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenLock24: ImageVector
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
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15f, 6.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(22f)
                verticalLineTo(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(13f, 6f)
                horizontalLineToRelative(1.05f)
                curveToRelative(-0.03f, 0.16f, -0.05f, 0.33f, -0.05f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.96f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(6.02f)
                lineTo(13f, 6f)
                close()
                moveToRelative(3.24f, 11.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(16.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(11f, 6f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineToRelative(15.96f)
                lineTo(11f, 22f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 22f, 2f, 21.2f, 2f, 20.25f)
                verticalLineTo(7.75f)
                curveTo(2f, 6.78f, 2.78f, 6f, 3.75f, 6f)
                horizontalLineTo(11f)
                close()
                moveTo(9.24f, 17.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _DualScreenLock24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenLock24: ImageVector? = null
