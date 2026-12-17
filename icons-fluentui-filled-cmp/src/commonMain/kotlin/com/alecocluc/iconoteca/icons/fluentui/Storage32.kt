package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Storage32: ImageVector
    get() {
        if (_Storage32 != null) {
            return _Storage32!!
        }
        _Storage32 = ImageVector.Builder(
            name = "Storage32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 13.5f)
                verticalLineToRelative(5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 23f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 9f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(21f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(3.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Storage32!!
    }

@Suppress("ObjectPropertyName")
private var _Storage32: ImageVector? = null
