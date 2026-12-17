package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyInr: ImageVector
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
                moveTo(212f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(172f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                horizontalLineToRelative(-5f)
                lineToRelative(65f, 59.12f)
                arcToRelative(12f, 12f, 0f, true, true, -16.14f, 17.76f)
                lineToRelative(-88f, -80f)
                arcTo(12f, 12f, 0f, false, true, 72f, 132f)
                horizontalLineToRelative(36f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(68f)
                arcToRelative(40f, 40f, 0f, false, false, -32f, -16f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(157.91f)
                arcToRelative(64f, 64f, 0f, false, true, 9.4f, 16f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 80f)
                close()
            }
        }.build()
        return _CurrencyInr!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyInr: ImageVector? = null
