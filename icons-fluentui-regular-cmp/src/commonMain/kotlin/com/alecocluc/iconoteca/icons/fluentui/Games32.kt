package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games32: ImageVector
    get() {
        if (_Games32 != null) {
            return _Games32!!
        }
        _Games32 = ImageVector.Builder(
            name = "Games32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 19f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-12f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-8f, 4f)
                arcTo(10f, 10f, 0f, false, true, 12f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                horizontalLineToRelative(-8f)
                arcTo(10f, 10f, 0f, false, true, 2f, 16f)
                close()
                moveToRelative(10f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Games32!!
    }

@Suppress("ObjectPropertyName")
private var _Games32: ImageVector? = null
