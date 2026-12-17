package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardSplit16: ImageVector
    get() {
        if (_BoardSplit16 != null) {
            return _BoardSplit16!!
        }
        _BoardSplit16 = ImageVector.Builder(
            name = "BoardSplit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(7f)
                verticalLineTo(2f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(5.5f, 8f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(0f, -6.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(2f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
                moveTo(9f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _BoardSplit16!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit16: ImageVector? = null
