package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUp20: ImageVector
    get() {
        if (_ChevronUp20 != null) {
            return _ChevronUp20!!
        }
        _ChevronUp20 = ImageVector.Builder(
            name = "ChevronUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.15f, 12.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(9.6f, 6.16f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, 0.78f, 0f)
                lineToRelative(5.46f, 5.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 7.2f)
                lineToRelative(-5.15f, 5.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                close()
            }
        }.build()
        return _ChevronUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp20: ImageVector? = null
