package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TooltipQuote20: ImageVector
    get() {
        if (_TooltipQuote20 != null) {
            return _TooltipQuote20!!
        }
        _TooltipQuote20 = ImageVector.Builder(
            name = "TooltipQuote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                curveToRelative(-0.2f, 0.67f, -0.5f, 1.1f, -0.65f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                arcTo(4.97f, 4.97f, 0f, false, false, 7f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                curveToRelative(-0.2f, 0.67f, -0.5f, 1.1f, -0.65f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                arcTo(4.97f, 4.97f, 0f, false, false, 10f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.42f)
                lineToRelative(-1.48f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, 0f)
                lineTo(5.56f, 12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1.86f)
                curveToRelative(0.18f, 0f, 0.35f, 0.1f, 0.44f, 0.26f)
                lineToRelative(1.2f, 2.2f)
                lineToRelative(1.18f, -2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, -0.26f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveTo(2.5f, 14f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.54f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(15f, 1f)
                horizontalLineTo(8.93f)
                lineToRelative(0.55f, -1f)
                horizontalLineToRelative(8.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-15f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-10f)
                close()
            }
        }.build()
        return _TooltipQuote20!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote20: ImageVector? = null
