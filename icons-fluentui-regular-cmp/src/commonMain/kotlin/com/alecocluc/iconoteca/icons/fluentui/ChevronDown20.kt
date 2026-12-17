package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDown20: ImageVector
    get() {
        if (_ChevronDown20 != null) {
            return _ChevronDown20!!
        }
        _ChevronDown20 = ImageVector.Builder(
            name = "ChevronDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.85f, 7.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-5.46f, 5.49f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, -0.78f, 0f)
                lineTo(4.15f, 8.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 12.8f)
                lineToRelative(5.15f, -5.16f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ChevronDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown20: ImageVector? = null
