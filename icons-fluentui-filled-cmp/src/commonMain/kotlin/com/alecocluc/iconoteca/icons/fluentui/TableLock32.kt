package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableLock32: ImageVector
    get() {
        if (_TableLock32 != null) {
            return _TableLock32!!
        }
        _TableLock32 = ImageVector.Builder(
            name = "TableLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-8f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                curveToRelative(-0.46f, 0.6f, -0.78f, 1.33f, -0.92f, 2.1f)
                arcToRelative(4f, 4f, 0f, false, false, -2.54f, 1.9f)
                horizontalLineTo(12f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(12f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, 2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2.42f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 2f, -0.42f)
                close()
                moveToRelative(-12f, 8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6f)
                close()
                moveTo(22f, 4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-12f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-8f)
                close()
                moveTo(4f, 22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(16.5f, -2.5f)
                horizontalLineTo(20f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(2f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(19f)
                close()
                moveToRelative(3.5f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _TableLock32!!
    }

@Suppress("ObjectPropertyName")
private var _TableLock32: ImageVector? = null
