package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedKey24: ImageVector
    get() {
        if (_LockClosedKey24 != null) {
            return _LockClosedKey24!!
        }
        _LockClosedKey24 = ImageVector.Builder(
            name = "LockClosedKey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 12f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                horizontalLineTo(18f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.59f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.7f)
                lineToRelative(3.81f, -3.82f)
                arcTo(3.5f, 3.5f, 0f, false, true, 19.5f, 12f)
                close()
                moveTo(12f, 1f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(2.01f)
                curveToRelative(1.6f, 0.12f, 2.88f, 1.4f, 3f, 3.02f)
                arcToRelative(4.55f, 4.55f, 0f, false, false, -1.5f, 0.08f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.75f, -1.61f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.8f)
                arcToRelative(2f, 2f, 0f, false, false, -0.05f, 0.41f)
                verticalLineTo(22f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3f, -3.24f)
                verticalLineTo(6f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(0f, 12.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(8f, 0.25f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(12f, 2.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12f, 2.5f)
                close()
            }
        }.build()
        return _LockClosedKey24!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedKey24: ImageVector? = null
