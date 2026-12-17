package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleUp16: ImageVector
    get() {
        if (_ChevronDoubleUp16 != null) {
            return _ChevronDoubleUp16!!
        }
        _ChevronDoubleUp16 = ImageVector.Builder(
            name = "ChevronDoubleUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.72f, 7.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.07f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.07f)
                lineTo(8f, 8.21f)
                lineToRelative(-4.15f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, -0.07f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.07f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.07f)
                lineTo(8f, 4.21f)
                lineTo(3.85f, 8.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, -0.07f)
                close()
            }
        }.build()
        return _ChevronDoubleUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleUp16: ImageVector? = null
