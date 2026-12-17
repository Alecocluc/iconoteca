package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TooltipQuote32: ImageVector
    get() {
        if (_TooltipQuote32 != null) {
            return _TooltipQuote32!!
        }
        _TooltipQuote32 = ImageVector.Builder(
            name = "TooltipQuote32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 27f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveTo(9.68f, 24f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5.49f)
                lineToRelative(1.2f, 2f)
                close()
                moveToRelative(9.07f, -22f)
                curveTo(20.55f, 2f, 22f, 3.46f, 22f, 5.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-3.18f)
                lineToRelative(-2.71f, 4.51f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 0.11f)
                lineToRelative(-0.08f, -0.1f)
                lineTo(8.44f, 19f)
                horizontalLineTo(5.24f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineTo(5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(29f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(14.32f)
                lineToRelative(1.2f, -2f)
                horizontalLineTo(29f)
                close()
                moveTo(8f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.34f, 0.94f)
                arcToRelative(5.17f, 5.17f, 0f, false, true, -0.75f, 1.08f)
                arcToRelative(2.67f, 2.67f, 0f, false, true, -0.2f, 0.18f)
                arcToRelative(1f, 1f, 0f, false, false, 1.21f, 1.6f)
                lineToRelative(0.02f, -0.01f)
                lineToRelative(0.03f, -0.03f)
                arcToRelative(3.14f, 3.14f, 0f, false, false, 0.38f, -0.36f)
                curveToRelative(0.23f, -0.24f, 0.53f, -0.59f, 0.82f, -1.06f)
                arcTo(8.16f, 8.16f, 0f, false, false, 11f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.34f, 0.94f)
                arcToRelative(5.17f, 5.17f, 0f, false, true, -0.75f, 1.08f)
                arcToRelative(2.65f, 2.65f, 0f, false, true, -0.2f, 0.18f)
                arcToRelative(1f, 1f, 0f, false, false, 1.21f, 1.6f)
                lineToRelative(0.02f, -0.01f)
                lineToRelative(0.03f, -0.03f)
                arcToRelative(3.14f, 3.14f, 0f, false, false, 0.38f, -0.36f)
                curveToRelative(0.23f, -0.24f, 0.53f, -0.59f, 0.82f, -1.06f)
                arcTo(8.16f, 8.16f, 0f, false, false, 17f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _TooltipQuote32!!
    }

@Suppress("ObjectPropertyName")
private var _TooltipQuote32: ImageVector? = null
