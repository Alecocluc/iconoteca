package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tablet48: ImageVector
    get() {
        if (_Tablet48 != null) {
            return _Tablet48!!
        }
        _Tablet48 = ImageVector.Builder(
            name = "Tablet48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.25f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(44f, 38.1f, 42.1f, 40f, 39.75f, 40f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveTo(20f, 31f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Tablet48!!
    }

@Suppress("ObjectPropertyName")
private var _Tablet48: ImageVector? = null
