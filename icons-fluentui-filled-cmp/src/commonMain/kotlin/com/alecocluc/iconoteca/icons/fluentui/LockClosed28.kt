package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LockClosed28: ImageVector
    get() {
        if (_LockClosed28 != null) {
            return _LockClosed28!!
        }
        _LockClosed28 = ImageVector.Builder(
            name = "LockClosed28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5.5f, 5.5f)
                verticalLineTo(10f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.5f, 3.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 26f)
                horizontalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 22.25f)
                verticalLineToRelative(-8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.5f, -3.74f)
                verticalLineTo(7.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 14f, 2f)
                close()
                moveToRelative(0f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(0f, -13f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(10f)
                horizontalLineToRelative(8f)
                verticalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
        }.build()
        return _LockClosed28!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed28: ImageVector? = null
