package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight16: ImageVector
    get() {
        if (_ChevronRight16 != null) {
            return _ChevronRight16!!
        }
        _ChevronRight16 = ImageVector.Builder(
            name = "ChevronRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.74f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.04f, 1.06f)
                lineTo(9.23f, 8f)
                lineTo(5.7f, 11.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, 1.02f)
                lineToRelative(4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.02f)
                lineToRelative(-4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -0.04f)
                close()
            }
        }.build()
        return _ChevronRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight16: ImageVector? = null
