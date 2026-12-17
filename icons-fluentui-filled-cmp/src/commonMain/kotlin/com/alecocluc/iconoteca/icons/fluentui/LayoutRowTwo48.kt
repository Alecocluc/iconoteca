package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwo48: ImageVector
    get() {
        if (_LayoutRowTwo48 != null) {
            return _LayoutRowTwo48!!
        }
        _LayoutRowTwo48 = ImageVector.Builder(
            name = "LayoutRowTwo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(10.5f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(-10.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(42f, 25.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(10.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _LayoutRowTwo48!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwo48: ImageVector? = null
