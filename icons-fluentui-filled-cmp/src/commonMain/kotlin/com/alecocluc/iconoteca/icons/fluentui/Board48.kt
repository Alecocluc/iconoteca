package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board48: ImageVector
    get() {
        if (_Board48 != null) {
            return _Board48!!
        }
        _Board48 = ImageVector.Builder(
            name = "Board48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 42f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(17f)
                verticalLineTo(42f)
                close()
                moveToRelative(19f, -6.25f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineTo(25.5f)
                verticalLineTo(31f)
                horizontalLineTo(42f)
                verticalLineToRelative(4.75f)
                close()
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(28.5f)
                horizontalLineTo(25.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10.25f)
                close()
                moveTo(23f, 17f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.75f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineTo(23f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _Board48!!
    }

@Suppress("ObjectPropertyName")
private var _Board48: ImageVector? = null
