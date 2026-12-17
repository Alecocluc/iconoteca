package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight24: ImageVector
    get() {
        if (_ChevronRight24 != null) {
            return _ChevronRight24!!
        }
        _ChevronRight24 = ImageVector.Builder(
            name = "ChevronRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(6.29f, 6.3f)
                lineToRelative(-6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                close()
            }
        }.build()
        return _ChevronRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight24: ImageVector? = null
