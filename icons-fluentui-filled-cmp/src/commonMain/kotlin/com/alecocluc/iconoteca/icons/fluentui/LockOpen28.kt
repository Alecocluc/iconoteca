package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LockOpen28: ImageVector
    get() {
        if (_LockOpen28 != null) {
            return _LockOpen28!!
        }
        _LockOpen28 = ImageVector.Builder(
            name = "LockOpen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 2f)
                arcTo(5.5f, 5.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23f, 13.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 26f)
                horizontalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 22.25f)
                verticalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 8.75f, 10f)
                horizontalLineTo(16f)
                verticalLineTo(7.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 21.5f, 2f)
                close()
                moveTo(14f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _LockOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen28: ImageVector? = null
