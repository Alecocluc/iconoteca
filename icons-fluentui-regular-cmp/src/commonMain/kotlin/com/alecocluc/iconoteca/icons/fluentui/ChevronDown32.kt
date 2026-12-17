package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDown32: ImageVector
    get() {
        if (_ChevronDown32 != null) {
            return _ChevronDown32!!
        }
        _ChevronDown32 = ImageVector.Builder(
            name = "ChevronDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.3f, 11.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(9.3f, 9.29f)
                lineToRelative(9.3f, -9.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-10f, -10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
            }
        }.build()
        return _ChevronDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown32: ImageVector? = null
