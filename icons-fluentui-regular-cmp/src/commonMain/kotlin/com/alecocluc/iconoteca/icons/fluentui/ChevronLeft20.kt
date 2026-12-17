package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronLeft20: ImageVector
    get() {
        if (_ChevronLeft20 != null) {
            return _ChevronLeft20!!
        }
        _ChevronLeft20 = ImageVector.Builder(
            name = "ChevronLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.35f, 15.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(6.16f, 10.4f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, 0f, -0.78f)
                lineToRelative(5.49f, -5.46f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(7.2f, 10f)
                lineToRelative(5.16f, 5.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _ChevronLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft20: ImageVector? = null
