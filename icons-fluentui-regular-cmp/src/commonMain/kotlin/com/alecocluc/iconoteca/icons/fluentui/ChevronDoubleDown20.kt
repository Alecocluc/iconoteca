package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleDown20: ImageVector
    get() {
        if (_ChevronDoubleDown20 != null) {
            return _ChevronDoubleDown20!!
        }
        _ChevronDoubleDown20 = ImageVector.Builder(
            name = "ChevronDoubleDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.15f, 9.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 14.79f)
                lineToRelative(5.15f, -5.14f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 9.79f)
                lineToRelative(5.15f, -5.14f)
                close()
            }
        }.build()
        return _ChevronDoubleDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleDown20: ImageVector? = null
