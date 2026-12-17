package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight28: ImageVector
    get() {
        if (_ChevronRight28 != null) {
            return _ChevronRight28!!
        }
        _ChevronRight28 = ImageVector.Builder(
            name = "ChevronRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.54f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(8.75f, 8.74f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-8.75f, 8.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(8.05f, -8.04f)
                lineToRelative(-8.05f, -8.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
            }
        }.build()
        return _ChevronRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight28: ImageVector? = null
