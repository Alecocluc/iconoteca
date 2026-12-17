package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown28: ImageVector
    get() {
        if (_ChevronDown28 != null) {
            return _ChevronDown28!!
        }
        _ChevronDown28 = ImageVector.Builder(
            name = "ChevronDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 9.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(8.3f, 8.29f)
                lineToRelative(8.3f, -8.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-9f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-9f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
            }
        }.build()
        return _ChevronDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown28: ImageVector? = null
