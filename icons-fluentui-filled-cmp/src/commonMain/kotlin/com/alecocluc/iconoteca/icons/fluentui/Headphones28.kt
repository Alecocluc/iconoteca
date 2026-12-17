package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Headphones28: ImageVector
    get() {
        if (_Headphones28 != null) {
            return _Headphones28!!
        }
        _Headphones28 = ImageVector.Builder(
            name = "Headphones28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 22f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _Headphones28!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones28: ImageVector? = null
