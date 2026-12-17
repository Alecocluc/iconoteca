package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleLeft20: ImageVector
    get() {
        if (_ChevronDoubleLeft20 != null) {
            return _ChevronDoubleLeft20!!
        }
        _ChevronDoubleLeft20 = ImageVector.Builder(
            name = "ChevronDoubleLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.65f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(5.21f, 10f)
                lineToRelative(5.14f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(5.5f, -5.5f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(10.21f, 10f)
                lineToRelative(5.14f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(5.5f, -5.5f)
                close()
            }
        }.build()
        return _ChevronDoubleLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleLeft20: ImageVector? = null
