package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardSplit28: ImageVector
    get() {
        if (_BoardSplit28 != null) {
            return _BoardSplit28!!
        }
        _BoardSplit28 = ImageVector.Builder(
            name = "BoardSplit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(13f)
                verticalLineTo(3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(16f, 14.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(16f)
                verticalLineTo(14.5f)
                close()
                moveTo(21.25f, 25f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(25f)
                verticalLineToRelative(3.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                close()
                moveTo(25f, 16.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(25f)
                verticalLineToRelative(5f)
                close()
                moveTo(17.5f, 3f)
                verticalLineToRelative(7f)
                horizontalLineTo(25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(17.5f)
                close()
            }
        }.build()
        return _BoardSplit28!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit28: ImageVector? = null
