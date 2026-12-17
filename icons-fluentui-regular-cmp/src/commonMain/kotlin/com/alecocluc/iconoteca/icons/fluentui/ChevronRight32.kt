package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronRight32: ImageVector
    get() {
        if (_ChevronRight32 != null) {
            return _ChevronRight32!!
        }
        _ChevronRight32 = ImageVector.Builder(
            name = "ChevronRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.3f, 26.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(9.29f, -9.3f)
                lineToRelative(-9.3f, -9.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineToRelative(10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-10f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                close()
            }
        }.build()
        return _ChevronRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight32: ImageVector? = null
