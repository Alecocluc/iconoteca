package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuote24: ImageVector
    get() {
        if (_TooltipQuote24 != null) {
            return _TooltipQuote24!!
        }
        _TooltipQuote24 = ImageVector.Builder(
            name = "TooltipQuote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 2f)
                curveTo(3.01f, 2f, 2f, 3f, 2f, 4.25f)
                verticalLineToRelative(7.5f)
                curveTo(2f, 12.99f, 3f, 14f, 4.25f, 14f)
                horizontalLineToRelative(1.94f)
                lineToRelative(1.9f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.32f, 0f)
                lineToRelative(1.9f, -3.6f)
                horizontalLineToRelative(1.94f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(5.5f, 6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                curveToRelative(0f, 2.15f, -1.29f, 3.6f, -1.72f, 4.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                curveToRelative(0.2f, -0.2f, 0.61f, -0.66f, 0.91f, -1.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.64f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                curveToRelative(0f, 2.15f, -1.29f, 3.6f, -1.72f, 4.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                curveToRelative(0.2f, -0.2f, 0.61f, -0.66f, 0.91f, -1.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.64f)
                verticalLineToRelative(-1f)
                close()
                moveTo(2.75f, 16.5f)
                horizontalLineToRelative(3.63f)
                lineToRelative(0.79f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(18.5f, 1.5f)
                horizontalLineTo(10.33f)
                lineToRelative(0.8f, -1.5f)
                horizontalLineToRelative(10.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(2f, 21.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TooltipQuote24!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote24: ImageVector? = null
