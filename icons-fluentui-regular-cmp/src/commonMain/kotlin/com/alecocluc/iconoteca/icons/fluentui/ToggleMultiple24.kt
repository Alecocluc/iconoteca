package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleMultiple24: ImageVector
    get() {
        if (_ToggleMultiple24 != null) {
            return _ToggleMultiple24!!
        }
        _ToggleMultiple24 = ImageVector.Builder(
            name = "ToggleMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 8.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -6.5f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(11f, 1.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                close()
                moveToRelative(0f, 16f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(2f, 17.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 13f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 17.5f)
                close()
                moveToRelative(4.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _ToggleMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleMultiple24: ImageVector? = null
