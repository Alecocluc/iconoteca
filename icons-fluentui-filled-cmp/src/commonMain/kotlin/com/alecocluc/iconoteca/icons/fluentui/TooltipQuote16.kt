package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuote16: ImageVector
    get() {
        if (_TooltipQuote16 != null) {
            return _TooltipQuote16!!
        }
        _TooltipQuote16 = ImageVector.Builder(
            name = "TooltipQuote16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-5.43f, -2f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.07f)
                lineToRelative(0.5f, 1f)
                close()
                moveTo(8.25f, 1f)
                curveTo(9.22f, 1f, 10f, 1.78f, 10f, 2.75f)
                verticalLineToRelative(4.5f)
                curveTo(10f, 8.22f, 9.22f, 9f, 8.25f, 9f)
                horizontalLineToRelative(-0.94f)
                lineToRelative(-1.36f, 2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0f)
                lineTo(3.7f, 9f)
                horizontalLineToRelative(-0.94f)
                curveTo(1.78f, 9f, 1f, 8.22f, 1f, 7.25f)
                verticalLineToRelative(-4.5f)
                curveTo(1f, 1.78f, 1.78f, 1f, 2.75f, 1f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(6.25f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.93f)
                lineToRelative(0.5f, -1f)
                horizontalLineToRelative(7.07f)
                close()
                moveToRelative(-11f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.4f)
                lineTo(3f, 3.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -0.7f, 1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.78f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.82f, 1.82f, 0f, false, false, 0.24f, -0.23f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 0.96f, -2.8f)
                lineTo(5f, 3.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.42f)
                lineTo(4.5f, 3f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.4f)
                lineTo(6f, 3.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -0.7f, 1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.78f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.82f, 1.82f, 0f, false, false, 0.24f, -0.23f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 0.96f, -2.8f)
                lineTo(8f, 3.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.42f)
                lineTo(7.5f, 3f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _TooltipQuote16!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote16: ImageVector? = null
