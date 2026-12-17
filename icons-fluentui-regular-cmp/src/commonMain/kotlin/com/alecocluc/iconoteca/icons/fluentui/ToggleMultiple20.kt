package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ToggleMultiple20: ImageVector
    get() {
        if (_ToggleMultiple20 != null) {
            return _ToggleMultiple20!!
        }
        _ToggleMultiple20 = ImageVector.Builder(
            name = "ToggleMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 9f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 5.5f)
                close()
                moveTo(6.5f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(7f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(3f, 14.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 14.5f)
                close()
                moveTo(6.5f, 12f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _ToggleMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleMultiple20: ImageVector? = null
