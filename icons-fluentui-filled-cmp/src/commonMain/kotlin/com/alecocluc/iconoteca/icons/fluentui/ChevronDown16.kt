package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown16: ImageVector
    get() {
        if (_ChevronDown16 != null) {
            return _ChevronDown16!!
        }
        _ChevronDown16 = ImageVector.Builder(
            name = "ChevronDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.2f, 5.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.04f)
                lineTo(8f, 9.23f)
                lineToRelative(3.74f, -3.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.02f, 1.1f)
                lineToRelative(-4.25f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.02f, 0f)
                lineToRelative(-4.25f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, -1.06f)
                close()
            }
        }.build()
        return _ChevronDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown16: ImageVector? = null
