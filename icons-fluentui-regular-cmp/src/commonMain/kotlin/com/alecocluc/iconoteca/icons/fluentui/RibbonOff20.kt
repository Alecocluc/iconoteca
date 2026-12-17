package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonOff20: ImageVector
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
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14f, 14.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.43f)
                lineTo(10f, 16.08f)
                lineToRelative(-3.25f, 1.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 17.5f)
                verticalLineToRelative(-5.03f)
                arcToRelative(5.98f, 5.98f, 0f, false, true, -1.38f, -7.14f)
                close()
                moveToRelative(8.05f, 8.05f)
                arcTo(5.98f, 5.98f, 0f, false, true, 7f, 13.2f)
                verticalLineToRelative(3.44f)
                lineToRelative(2.75f, -1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0f)
                lineTo(13f, 16.64f)
                verticalLineTo(13.7f)
                lineToRelative(-0.33f, -0.33f)
                close()
                moveToRelative(-0.76f, -0.76f)
                lineTo(5.38f, 6.1f)
                arcTo(4.98f, 4.98f, 0f, false, false, 10f, 13f)
                curveToRelative(0.68f, 0f, 1.32f, -0.13f, 1.91f, -0.38f)
                close()
                moveTo(15f, 8f)
                curveToRelative(0f, 1.35f, -0.53f, 2.57f, -1.4f, 3.47f)
                lineToRelative(0.7f, 0.71f)
                arcTo(6f, 6f, 0f, false, false, 5.82f, 3.7f)
                lineToRelative(0.7f, 0.7f)
                arcTo(4.98f, 4.98f, 0f, false, true, 15f, 8f)
                close()
            }
        }.build()
        return _RibbonOff20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff20: ImageVector? = null
