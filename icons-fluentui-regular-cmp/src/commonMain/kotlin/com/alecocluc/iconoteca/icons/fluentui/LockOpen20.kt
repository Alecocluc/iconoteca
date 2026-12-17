package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockOpen20: ImageVector
    get() {
        if (_LockOpen20 != null) {
            return _LockOpen20!!
        }
        _LockOpen20 = ImageVector.Builder(
            name = "LockOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 1f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 9.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 7f)
                horizontalLineTo(11f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveTo(6.5f, 8f)
                curveTo(5.67f, 8f, 5f, 8.67f, 5f, 9.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _LockOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen20: ImageVector? = null
