package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDown12: ImageVector
    get() {
        if (_ChevronDown12 != null) {
            return _ChevronDown12!!
        }
        _ChevronDown12 = ImageVector.Builder(
            name = "ChevronDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 4.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(6f, 7.79f)
                lineToRelative(3.15f, -3.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChevronDown12!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown12: ImageVector? = null
