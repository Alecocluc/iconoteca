package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TooltipQuote16: ImageVector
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
                moveTo(2.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(4f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(1.05f, 2.1f)
                lineToRelative(1.05f, -2.1f)
                lineToRelative(0.04f, -0.06f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 8f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8.25f, 2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(1.84f, 1f)
                curveToRelative(0.2f, 0.05f, 0.37f, 0.21f, 0.4f, 0.43f)
                lineToRelative(0.03f, 0.19f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -1.2f, 3.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.78f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, 0.14f, -0.14f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, 0.55f, -0.89f)
                lineToRelative(-0.03f, 0.02f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 4.5f)
                verticalLineToRelative(-1f)
                lineToRelative(0.01f, -0.1f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(1.1f)
                close()
                moveToRelative(3f, 0f)
                curveToRelative(0.2f, 0.05f, 0.37f, 0.21f, 0.4f, 0.43f)
                lineToRelative(0.03f, 0.19f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -1.2f, 3.01f)
                verticalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.78f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, 0.14f, -0.14f)
                arcToRelative(2.7f, 2.7f, 0f, false, false, 0.55f, -0.89f)
                lineToRelative(-0.03f, 0.02f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 4.5f)
                verticalLineToRelative(-1f)
                lineToRelative(0.01f, -0.1f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(1.1f)
                close()
            }
        }.build()
        return _TooltipQuote16!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote16: ImageVector? = null
