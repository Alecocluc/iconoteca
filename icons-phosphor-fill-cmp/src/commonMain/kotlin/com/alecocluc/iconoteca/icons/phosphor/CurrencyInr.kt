package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyInr: ImageVector
    get() {
        if (_CurrencyInr != null) {
            return _CurrencyInr!!
        }
        _CurrencyInr = ImageVector.Builder(
            name = "CurrencyInr",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(29.25f, 64f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(160f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                horizontalLineToRelative(-2.71f)
                lineToRelative(48f, 42f)
                arcToRelative(8f, 8f, 0f, false, true, -10.54f, 12f)
                lineToRelative(-64f, -56f)
                arcTo(8f, 8f, 0f, false, true, 88f, 136f)
                horizontalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(51.69f)
                arcTo(32f, 32f, 0f, false, false, 112f, 72f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(147.74f)
                arcTo(48.15f, 48.15f, 0f, false, true, 157.25f, 88f)
                close()
            }
        }.build()
        return _CurrencyInr!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyInr: ImageVector? = null
