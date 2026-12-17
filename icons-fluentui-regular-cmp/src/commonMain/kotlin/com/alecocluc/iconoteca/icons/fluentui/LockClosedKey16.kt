package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockClosedKey16: ImageVector
    get() {
        if (_LockClosedKey16 != null) {
            return _LockClosedKey16!!
        }
        _LockClosedKey16 = ImageVector.Builder(
            name = "LockClosedKey16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 5.83f)
                verticalLineToRelative(0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.7f)
                lineToRelative(2.83f, -2.84f)
                arcTo(3f, 3f, 0f, false, true, 13f, 7f)
                close()
                moveTo(7f, 1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                curveToRelative(0.46f, 0f, 0.88f, 0.16f, 1.22f, 0.42f)
                arcToRelative(4f, 4f, 0f, false, false, -0.92f, 0.63f)
                arcTo(1f, 1f, 0f, false, false, 10f, 7f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2.04f)
                arcToRelative(2f, 2f, 0f, false, false, -0.04f, 0.41f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(0f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(6.75f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _LockClosedKey16!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosedKey16: ImageVector? = null
