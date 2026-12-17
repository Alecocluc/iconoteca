package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol48: ImageVector
    get() {
        if (_NumberSymbol48 != null) {
            return _NumberSymbol48!!
        }
        _NumberSymbol48 = ImageVector.Builder(
            name = "NumberSymbol48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.22f, 5.53f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.94f, -0.55f)
                lineTo(17.4f, 15f)
                horizontalLineTo(7.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(9.6f)
                lineTo(14.6f, 30f)
                horizontalLineTo(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(8.8f)
                lineToRelative(-1.77f, 9.48f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.94f, 0.55f)
                lineTo(17.1f, 33f)
                horizontalLineToRelative(10.94f)
                lineToRelative(-1.76f, 9.48f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.94f, 0.55f)
                lineTo(31.1f, 33f)
                horizontalLineToRelative(9.65f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-9.1f)
                lineToRelative(2.25f, -12f)
                horizontalLineToRelative(8.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-8.3f)
                lineToRelative(1.77f, -9.47f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.94f, -0.55f)
                lineTo(31.4f, 15f)
                horizontalLineTo(20.46f)
                lineToRelative(1.76f, -9.47f)
                close()
                moveTo(28.6f, 30f)
                horizontalLineTo(17.66f)
                lineToRelative(2.24f, -12f)
                horizontalLineToRelative(10.94f)
                lineTo(28.6f, 30f)
                close()
            }
        }.build()
        return _NumberSymbol48!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol48: ImageVector? = null
