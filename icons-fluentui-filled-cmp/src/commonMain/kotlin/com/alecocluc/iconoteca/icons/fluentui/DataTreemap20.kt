package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataTreemap20: ImageVector
    get() {
        if (_DataTreemap20 != null) {
            return _DataTreemap20!!
        }
        _DataTreemap20 = ImageVector.Builder(
            name = "DataTreemap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(9f, -5f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(8f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _DataTreemap20!!
    }

@Suppress("ObjectPropertyName")
private var _DataTreemap20: ImageVector? = null
