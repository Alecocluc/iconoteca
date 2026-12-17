package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Board48: ImageVector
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
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(8.5f, 35.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(23f)
                verticalLineToRelative(-20f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(16.25f)
                close()
                moveToRelative(17f, -4.75f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(31f)
                horizontalLineToRelative(-14f)
                close()
                moveToRelative(0f, -2.5f)
                horizontalLineToRelative(14f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(25.5f)
                verticalLineToRelative(20f)
                close()
                moveToRelative(-13.25f, -20f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(17f)
                horizontalLineTo(23f)
                verticalLineTo(8.5f)
                horizontalLineTo(12.25f)
                close()
            }
        }.build()
        return _Board48!!
    }

@Suppress("ObjectPropertyName")
private var _Board48: ImageVector? = null
