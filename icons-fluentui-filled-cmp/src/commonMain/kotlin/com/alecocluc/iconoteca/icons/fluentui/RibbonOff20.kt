package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonOff20: ImageVector
    get() {
        if (_RibbonOff20 != null) {
            return _RibbonOff20!!
        }
        _RibbonOff20 = ImageVector.Builder(
            name = "RibbonOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.62f, 5.33f)
                arcToRelative(6f, 6f, 0f, false, false, 8.04f, 8.04f)
                lineToRelative(0.75f, 0.75f)
                arcTo(6.97f, 6.97f, 0f, false, true, 6f, 13.75f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                lineTo(10f, 16f)
                lineToRelative(3.2f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, -0.4f)
                verticalLineToRelative(-2.8f)
                lineToRelative(3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.47f, 2.48f)
                close()
                moveToRelative(1.2f, -1.63f)
                lineToRelative(8.48f, 8.48f)
                arcTo(6f, 6f, 0f, false, false, 5.82f, 3.7f)
                close()
            }
        }.build()
        return _RibbonOff20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff20: ImageVector? = null
