package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionTopBottom24: ImageVector
    get() {
        if (_TextPositionTopBottom24 != null) {
            return _TextPositionTopBottom24!!
        }
        _TextPositionTopBottom24 = ImageVector.Builder(
            name = "TextPositionTopBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 4.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(7f, -7.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(11f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -8.5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _TextPositionTopBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionTopBottom24: ImageVector? = null
