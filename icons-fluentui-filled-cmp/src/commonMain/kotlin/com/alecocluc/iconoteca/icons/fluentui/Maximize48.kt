package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Maximize48: ImageVector
    get() {
        if (_Maximize48 != null) {
            return _Maximize48!!
        }
        _Maximize48 = ImageVector.Builder(
            name = "Maximize48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 11.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 11.5f, 6f)
                horizontalLineToRelative(25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5.5f, 5.5f)
                verticalLineToRelative(25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineToRelative(-25f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6f, 36.5f)
                verticalLineToRelative(-25f)
                close()
                moveTo(11.5f, 9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 11.5f)
                verticalLineToRelative(25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 36.5f, 9f)
                horizontalLineToRelative(-25f)
                close()
            }
        }.build()
        return _Maximize48!!
    }

@Suppress("ObjectPropertyName")
private var _Maximize48: ImageVector? = null
