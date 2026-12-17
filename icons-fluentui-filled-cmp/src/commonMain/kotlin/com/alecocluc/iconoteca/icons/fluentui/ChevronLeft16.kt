package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronLeft16: ImageVector
    get() {
        if (_ChevronLeft16 != null) {
            return _ChevronLeft16!!
        }
        _ChevronLeft16 = ImageVector.Builder(
            name = "ChevronLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.26f, 3.2f)
                curveToRelative(0.3f, 0.28f, 0.32f, 0.76f, 0.04f, 1.06f)
                lineTo(6.77f, 8f)
                lineToRelative(3.53f, 3.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.1f, 1.02f)
                lineToRelative(-4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.02f)
                lineToRelative(4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.04f)
                close()
            }
        }.build()
        return _ChevronLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft16: ImageVector? = null
