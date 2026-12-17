package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol24: ImageVector
    get() {
        if (_NumberSymbol24 != null) {
            return _NumberSymbol24!!
        }
        _NumberSymbol24 = ImageVector.Builder(
            name = "NumberSymbol24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.99f, 2.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, -0.28f)
                lineTo(8.5f, 8f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(4.46f)
                lineToRelative(-0.95f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.23f)
                lineToRelative(-0.97f, 5.11f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.28f)
                lineTo(8.5f, 16f)
                horizontalLineToRelative(5.47f)
                lineToRelative(-0.97f, 5.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.28f)
                lineTo(15.5f, 16f)
                horizontalLineToRelative(4.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-4.46f)
                lineToRelative(0.95f, -5f)
                horizontalLineToRelative(4.51f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-4.23f)
                lineTo(18f, 2.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.28f)
                lineTo(15.5f, 8f)
                horizontalLineToRelative(-5.47f)
                lineTo(11f, 2.9f)
                close()
                moveToRelative(-1.25f, 6.6f)
                horizontalLineToRelative(5.47f)
                lineToRelative(-0.94f, 5f)
                horizontalLineTo(8.79f)
                lineToRelative(0.95f, -5f)
                close()
            }
        }.build()
        return _NumberSymbol24!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol24: ImageVector? = null
