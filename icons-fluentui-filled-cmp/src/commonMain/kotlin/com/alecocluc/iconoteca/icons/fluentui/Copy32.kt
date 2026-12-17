package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Copy32: ImageVector
    get() {
        if (_Copy32 != null) {
            return _Copy32!!
        }
        _Copy32 = ImageVector.Builder(
            name = "Copy32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 19.5f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(3.39f)
                arcTo(4.5f, 4.5f, 0f, false, true, 15.5f, 29f)
                horizontalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(11.5f)
                close()
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16.5f, 3f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _Copy32!!
    }

@Suppress("ObjectPropertyName")
private var _Copy32: ImageVector? = null
