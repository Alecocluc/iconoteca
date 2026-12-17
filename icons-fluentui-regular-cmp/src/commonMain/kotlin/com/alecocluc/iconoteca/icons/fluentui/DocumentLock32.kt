package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLock32: ImageVector
    get() {
        if (_DocumentLock32 != null) {
            return _DocumentLock32!!
        }
        _DocumentLock32 = ImageVector.Builder(
            name = "DocumentLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(11f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 2f, -1.58f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-7f)
                curveToRelative(0f, 0.73f, -0.2f, 1.41f, -0.54f, 2f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(10.83f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.12f)
                lineTo(20.3f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 18.17f, 2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(16.59f, 8f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.41f)
                lineTo(24.59f, 10f)
                close()
                moveTo(5.5f, 19.5f)
                horizontalLineTo(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2.5f, 22f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 30.5f)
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
        return _DocumentLock32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLock32: ImageVector? = null
