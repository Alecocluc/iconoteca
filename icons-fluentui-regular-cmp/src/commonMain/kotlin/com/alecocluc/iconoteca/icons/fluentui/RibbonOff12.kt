package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonOff12: ImageVector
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
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.42f)
                lineTo(6f, 10.1f)
                lineToRelative(-1.22f, 0.82f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 10.5f)
                verticalLineTo(7.37f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2.68f, 3.4f)
                close()
                moveToRelative(3.6f, 3.6f)
                lineTo(3.52f, 4.21f)
                lineToRelative(-0.02f, 0.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.78f, 2.48f)
                close()
                moveTo(8.5f, 4.5f)
                curveToRelative(0f, 0.53f, -0.17f, 1.02f, -0.45f, 1.43f)
                lineToRelative(0.72f, 0.71f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.91f, -4.91f)
                lineToRelative(0.71f, 0.72f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 4.5f)
                close()
                moveTo(7f, 7.86f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(1.7f)
                lineToRelative(0.72f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                lineToRelative(0.72f, 0.49f)
                verticalLineTo(7.86f)
                close()
            }
        }.build()
        return _RibbonOff12!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff12: ImageVector? = null
