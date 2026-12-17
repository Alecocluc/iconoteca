package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionSquareRight24: ImageVector
    get() {
        if (_TextPositionSquareRight24 != null) {
            return _TextPositionSquareRight24!!
        }
        _TextPositionSquareRight24 = ImageVector.Builder(
            name = "TextPositionSquareRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 3.75f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(16.5f)
                close()
                moveToRelative(-9.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(1f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(-1f, -4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(10.5f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(-2f, -7.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(11f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 8.5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _TextPositionSquareRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionSquareRight24: ImageVector? = null
