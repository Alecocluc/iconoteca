package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonOff12: ImageVector
    get() {
        if (_RibbonOff12 != null) {
            return _RibbonOff12!!
        }
        _RibbonOff12 = ImageVector.Builder(
            name = "RibbonOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.68f, 3.39f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.43f, 4.43f)
                lineToRelative(0.73f, 0.73f)
                arcTo(3.98f, 3.98f, 0f, false, true, 4f, 8.46f)
                verticalLineToRelative(2.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.42f)
                lineTo(6f, 10.1f)
                lineToRelative(1.22f, 0.82f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 10.5f)
                verticalLineTo(8.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.68f, 3.4f)
                close()
                moveTo(9.5f, 4.5f)
                curveToRelative(0f, 0.8f, -0.27f, 1.55f, -0.73f, 2.14f)
                lineToRelative(-4.91f, -4.9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 4.5f)
                close()
            }
        }.build()
        return _RibbonOff12!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff12: ImageVector? = null
