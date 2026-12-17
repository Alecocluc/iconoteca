package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Filter24: ImageVector
    get() {
        if (_Filter24 != null) {
            return _Filter24!!
        }
        _Filter24 = ImageVector.Builder(
            name = "Filter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 16f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(14f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-2f, -5f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(16f)
                horizontalLineTo(8f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(19f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _Filter24!!
    }

@Suppress("ObjectPropertyName")
private var _Filter24: ImageVector? = null
