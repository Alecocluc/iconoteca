package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Laptop48: ImageVector
    get() {
        if (_Laptop48 != null) {
            return _Laptop48!!
        }
        _Laptop48 = ImageVector.Builder(
            name = "Laptop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12.25f)
                curveTo(8f, 9.9f, 9.9f, 8f, 12.25f, 8f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 8f, 40f, 9.9f, 40f, 12.25f)
                verticalLineToRelative(15.5f)
                curveTo(40f, 30.1f, 38.1f, 32f, 35.75f, 32f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 27.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveTo(5.25f, 35.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Laptop48!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop48: ImageVector? = null
