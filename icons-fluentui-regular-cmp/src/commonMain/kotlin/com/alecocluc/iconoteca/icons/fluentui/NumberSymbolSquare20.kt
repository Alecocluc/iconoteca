package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbolSquare20: ImageVector
    get() {
        if (_NumberSymbolSquare20 != null) {
            return _NumberSymbolSquare20!!
        }
        _NumberSymbolSquare20 = ImageVector.Builder(
            name = "NumberSymbolSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 6.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.39f, 0.6f)
                lineTo(9.19f, 8f)
                horizontalLineToRelative(2.48f)
                lineTo(12f, 6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.2f)
                lineToRelative(-0.3f, 1.4f)
                horizontalLineToRelative(0.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.02f)
                lineToRelative(-0.43f, 2f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(-0.34f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.3f, -1.4f)
                horizontalLineTo(8.33f)
                lineTo(8f, 13.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.3f, -1.4f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.02f)
                lineToRelative(0.43f, -2f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(0.34f, -1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.39f)
                close()
                moveTo(8.55f, 11f)
                horizontalLineToRelative(2.47f)
                lineToRelative(0.43f, -2f)
                horizontalLineTo(8.98f)
                lineToRelative(-0.43f, 2f)
                close()
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(5.5f, 4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _NumberSymbolSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare20: ImageVector? = null
