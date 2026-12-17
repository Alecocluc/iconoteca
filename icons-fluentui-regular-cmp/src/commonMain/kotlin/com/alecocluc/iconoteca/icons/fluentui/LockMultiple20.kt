package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockMultiple20: ImageVector
    get() {
        if (_LockMultiple20 != null) {
            return _LockMultiple20!!
        }
        _LockMultiple20 = ImageVector.Builder(
            name = "LockMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(9.5f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 13f, 4.5f)
                verticalLineToRelative(1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 13.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 1f)
                close()
                moveToRelative(-3f, 6f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                close()
            }
        }.build()
        return _LockMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _LockMultiple20: ImageVector? = null
