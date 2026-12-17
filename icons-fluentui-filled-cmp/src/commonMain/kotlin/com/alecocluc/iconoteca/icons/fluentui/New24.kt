package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.New24: ImageVector
    get() {
        if (_New24 != null) {
            return _New24!!
        }
        _New24 = ImageVector.Builder(
            name = "New24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(4f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(7.7f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(7f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineToRelative(-7f, -7f)
                close()
            }
        }.build()
        return _New24!!
    }

@Suppress("ObjectPropertyName")
private var _New24: ImageVector? = null
