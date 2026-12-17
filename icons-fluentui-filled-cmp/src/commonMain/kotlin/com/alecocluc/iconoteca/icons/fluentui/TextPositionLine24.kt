package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionLine24: ImageVector
    get() {
        if (_TextPositionLine24 != null) {
            return _TextPositionLine24!!
        }
        _TextPositionLine24 = ImageVector.Builder(
            name = "TextPositionLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(3.25f, 5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(11f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 8.5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(11f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveToRelative(6.75f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(-10f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _TextPositionLine24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionLine24: ImageVector? = null
