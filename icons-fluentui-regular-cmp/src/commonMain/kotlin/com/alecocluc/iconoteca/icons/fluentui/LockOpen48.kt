package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockOpen48: ImageVector
    get() {
        if (_LockOpen48 != null) {
            return _LockOpen48!!
        }
        _LockOpen48 = ImageVector.Builder(
            name = "LockOpen48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37f, 4f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                verticalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(13f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.25f)
                curveTo(36.2f, 18f, 39f, 20.8f, 39f, 24.25f)
                verticalLineToRelative(13.5f)
                curveTo(39f, 41.2f, 36.2f, 44f, 32.75f, 44f)
                horizontalLineToRelative(-17.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 9f, 37.75f)
                verticalLineToRelative(-13.5f)
                curveTo(9f, 20.8f, 11.8f, 18f, 15.25f, 18f)
                horizontalLineTo(28f)
                verticalLineToRelative(-5f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                close()
                moveTo(15.25f, 20.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(17.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-13.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-17.5f)
                close()
                moveToRelative(8.75f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _LockOpen48!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen48: ImageVector? = null
