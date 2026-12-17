package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronLeft28: ImageVector
    get() {
        if (_ChevronLeft28 != null) {
            return _ChevronLeft28!!
        }
        _ChevronLeft28 = ImageVector.Builder(
            name = "ChevronLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.46f, 23.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineTo(8.3f, 14.47f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(8.75f, -8.75f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.42f)
                lineToRelative(-8.05f, 8.04f)
                lineToRelative(8.05f, 8.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                close()
            }
        }.build()
        return _ChevronLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft28: ImageVector? = null
