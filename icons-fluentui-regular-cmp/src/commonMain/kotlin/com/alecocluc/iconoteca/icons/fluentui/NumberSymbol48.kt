package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol48: ImageVector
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
                moveTo(21.98f, 5.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.46f, -0.46f)
                lineTo(17.66f, 15f)
                horizontalLineTo(7.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(9.94f)
                lineTo(14.86f, 30f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(9.14f)
                lineToRelative(-1.87f, 10.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.46f, 0.46f)
                lineToRelative(1.95f, -10.48f)
                horizontalLineTo(28.4f)
                lineToRelative(-1.87f, 10.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.46f, 0.46f)
                lineToRelative(1.95f, -10.48f)
                horizontalLineToRelative(9.82f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(31.4f)
                lineToRelative(2.33f, -12.5f)
                horizontalLineToRelative(9.02f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(34.2f)
                lineToRelative(1.78f, -9.52f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.46f, -0.46f)
                lineTo(31.66f, 15f)
                horizontalLineTo(20.2f)
                lineToRelative(1.78f, -9.52f)
                close()
                moveTo(28.86f, 30f)
                horizontalLineTo(17.4f)
                lineToRelative(2.33f, -12.5f)
                horizontalLineTo(31.2f)
                lineTo(28.86f, 30f)
                close()
            }
        }.build()
        return _NumberSymbol48!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol48: ImageVector? = null
