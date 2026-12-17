package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleUp20: ImageVector
    get() {
        if (_ChevronDoubleUp20 != null) {
            return _ChevronDoubleUp20!!
        }
        _ChevronDoubleUp20 = ImageVector.Builder(
            name = "ChevronDoubleUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 10.21f)
                lineToRelative(-5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(5.5f, -5.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 9f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 5.21f)
                lineToRelative(-5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(5.5f, -5.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 4f)
                close()
            }
        }.build()
        return _ChevronDoubleUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleUp20: ImageVector? = null
