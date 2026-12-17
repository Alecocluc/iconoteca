package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TooltipQuote24: ImageVector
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
                moveTo(6.25f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, 0.64f)
                curveToRelative(-0.3f, 0.67f, -0.71f, 1.13f, -0.91f, 1.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                arcTo(5.85f, 5.85f, 0f, false, false, 8.5f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, 0.64f)
                curveToRelative(-0.3f, 0.67f, -0.71f, 1.13f, -0.91f, 1.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                arcToRelative(5.85f, 5.85f, 0f, false, false, 1.72f, -4.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(2f, 4.25f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-1.94f)
                lineToRelative(-1.9f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, 0f)
                lineTo(6.19f, 14f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 13f, 2f, 11.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.4f)
                curveToRelative(0.27f, 0f, 0.53f, 0.15f, 0.66f, 0.4f)
                lineToRelative(1.44f, 2.74f)
                lineToRelative(1.44f, -2.74f)
                curveToRelative(0.13f, -0.25f, 0.39f, -0.4f, 0.67f, -0.4f)
                horizontalLineToRelative(2.39f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(2.13f, 13f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.42f)
                lineToRelative(-0.8f, -1.5f)
                close()
                moveToRelative(3.95f, 1.5f)
                horizontalLineToRelative(10.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(11.12f)
                lineToRelative(-0.79f, 1.5f)
                close()
                moveToRelative(-7.58f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-12f)
                close()
            }
        }.build()
        return _TooltipQuote24!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote24: ImageVector? = null
