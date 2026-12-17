package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol20: ImageVector
    get() {
        if (_NumberSymbol20 != null) {
            return _NumberSymbol20!!
        }
        _NumberSymbol20 = ImageVector.Builder(
            name = "NumberSymbol20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.99f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.98f, -0.2f)
                lineTo(7.09f, 7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3.39f)
                lineToRelative(-0.8f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.4f)
                lineTo(5f, 17.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.2f)
                lineToRelative(0.92f, -4.6f)
                horizontalLineToRelative(5f)
                lineToRelative(-0.9f, 4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.2f)
                lineToRelative(0.95f, -4.6f)
                horizontalLineToRelative(3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3.36f)
                lineToRelative(0.82f, -4f)
                horizontalLineToRelative(3.54f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-3.33f)
                lineToRelative(0.9f, -4.39f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.98f, -0.2f)
                lineToRelative(-0.95f, 4.6f)
                horizontalLineTo(8.11f)
                lineToRelative(0.88f, -4.41f)
                close()
                moveTo(7.91f, 8f)
                horizontalLineToRelative(5.03f)
                lineToRelative(-0.82f, 4f)
                horizontalLineToRelative(-5f)
                lineToRelative(0.79f, -4f)
                close()
            }
        }.build()
        return _NumberSymbol20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol20: ImageVector? = null
