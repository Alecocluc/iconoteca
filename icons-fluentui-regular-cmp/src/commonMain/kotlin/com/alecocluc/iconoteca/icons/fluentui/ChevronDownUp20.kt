package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDownUp20: ImageVector
    get() {
        if (_ChevronDownUp20 != null) {
            return _ChevronDownUp20!!
        }
        _ChevronDownUp20 = ImageVector.Builder(
            name = "ChevronDownUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.85f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 7.29f)
                lineTo(5.85f, 3.15f)
                close()
                moveToRelative(9f, 13f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(10f, 12.71f)
                lineToRelative(4.15f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
            }
        }.build()
        return _ChevronDownUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDownUp20: ImageVector? = null
