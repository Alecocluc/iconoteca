package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal2DashesSolid24: ImageVector
    get() {
        if (_LineHorizontal2DashesSolid24 != null) {
            return _LineHorizontal2DashesSolid24!!
        }
        _LineHorizontal2DashesSolid24 = ImageVector.Builder(
            name = "LineHorizontal2DashesSolid24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(7.5f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(18f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(3f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LineHorizontal2DashesSolid24!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal2DashesSolid24: ImageVector? = null
