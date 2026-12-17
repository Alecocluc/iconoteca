package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronRight20: ImageVector
    get() {
        if (_ChevronRight20 != null) {
            return _ChevronRight20!!
        }
        _ChevronRight20 = ImageVector.Builder(
            name = "ChevronRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.65f, 4.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.49f, 5.46f)
                curveToRelative(0.21f, 0.22f, 0.21f, 0.57f, 0f, 0.78f)
                lineToRelative(-5.49f, 5.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.8f, 10f)
                lineTo(7.65f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChevronRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight20: ImageVector? = null
