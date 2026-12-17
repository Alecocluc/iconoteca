package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedKey20: ImageVector
    get() {
        if (_LockClosedKey20 != null) {
            return _LockClosedKey20!!
        }
        _LockClosedKey20 = ImageVector.Builder(
            name = "LockClosedKey20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 5.83f)
                verticalLineToRelative(0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.7f)
                lineToRelative(2.83f, -2.84f)
                arcTo(3f, 3f, 0f, false, true, 16f, 10f)
                close()
                moveToRelative(-6f, -9f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(2.05f)
                curveToRelative(0.98f, 0.2f, 1.75f, 0.97f, 1.95f, 1.95f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 0.14f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.5f, 8f)
                horizontalLineToRelative(-7f)
                curveTo(5.67f, 8f, 5f, 8.67f, 5f, 9.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.54f)
                arcToRelative(2f, 2f, 0f, false, false, -0.04f, 0.41f)
                verticalLineTo(18f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveToRelative(0f, 10.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(6.75f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _LockClosedKey20!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedKey20: ImageVector? = null
