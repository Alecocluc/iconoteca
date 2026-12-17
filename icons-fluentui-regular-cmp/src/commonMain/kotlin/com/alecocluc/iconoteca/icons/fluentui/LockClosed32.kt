package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosed32: ImageVector
    get() {
        if (_LockClosed32 != null) {
            return _LockClosed32!!
        }
        _LockClosed32 = ImageVector.Builder(
            name = "LockClosed32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(3.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4f, 4.47f)
                verticalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 24.5f)
                verticalLineToRelative(-9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4f, -4.47f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveToRelative(-5.5f, 11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 15.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(5.5f, 5.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveTo(16f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _LockClosed32!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed32: ImageVector? = null
