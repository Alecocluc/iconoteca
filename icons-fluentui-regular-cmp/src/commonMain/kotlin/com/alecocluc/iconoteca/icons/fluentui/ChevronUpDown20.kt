package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUpDown20: ImageVector
    get() {
        if (_ChevronUpDown20 != null) {
            return _ChevronUpDown20!!
        }
        _ChevronUpDown20 = ImageVector.Builder(
            name = "ChevronUpDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.91f, 7.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.63f)
                lineTo(10f, 3.71f)
                lineTo(5.85f, 7.85f)
                lineToRelative(-0.07f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.76f)
                lineToRelative(4.5f, -4.5f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.06f)
                lineToRelative(4.5f, 4.5f)
                lineToRelative(0.06f, 0.07f)
                close()
                moveTo(5.1f, 12.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, -0.63f)
                lineTo(10f, 16.29f)
                lineToRelative(4.15f, -4.14f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.76f)
                lineToRelative(-4.5f, 4.5f)
                lineToRelative(-0.07f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.06f)
                lineToRelative(-4.5f, -4.5f)
                lineToRelative(-0.06f, -0.07f)
                close()
            }
        }.build()
        return _ChevronUpDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUpDown20: ImageVector? = null
