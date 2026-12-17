package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flow32: ImageVector
    get() {
        if (_Flow32 != null) {
            return _Flow32!!
        }
        _Flow32 = ImageVector.Builder(
            name = "Flow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.1f, 10.5f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-7f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(0.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 2f)
                close()
            }
        }.build()
        return _Flow32!!
    }

@Suppress("ObjectPropertyName")
private var _Flow32: ImageVector? = null
