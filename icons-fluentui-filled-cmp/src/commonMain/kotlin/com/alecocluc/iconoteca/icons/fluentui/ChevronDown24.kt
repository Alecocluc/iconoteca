package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown24: ImageVector
    get() {
        if (_ChevronDown24 != null) {
            return _ChevronDown24!!
        }
        _ChevronDown24 = ImageVector.Builder(
            name = "ChevronDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(6.3f, 6.29f)
                lineToRelative(6.3f, -6.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
            }
        }.build()
        return _ChevronDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown24: ImageVector? = null
