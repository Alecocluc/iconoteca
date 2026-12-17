package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVertical32: ImageVector
    get() {
        if (_DataBarVertical32 != null) {
            return _DataBarVertical32!!
        }
        _DataBarVertical32 = ImageVector.Builder(
            name = "DataBarVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11f, 6.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 3f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, true, 16.5f, 9f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                close()
            }
        }.build()
        return _DataBarVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVertical32: ImageVector? = null
