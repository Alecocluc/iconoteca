package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyJpy: ImageVector
    get() {
        if (_CurrencyJpy != null) {
            return _CurrencyJpy!!
        }
        _CurrencyJpy = ImageVector.Builder(
            name = "CurrencyJpy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 48f)
                lineToRelative(-72f, 88f)
                lineTo(56f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206.19f, 53.07f)
                lineTo(144.88f, 128f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                verticalLineTo(144f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(31.12f)
                lineTo(49.81f, 53.07f)
                arcTo(8f, 8f, 0f, false, true, 62.19f, 42.93f)
                lineTo(128f, 123.37f)
                lineToRelative(65.81f, -80.44f)
                arcToRelative(8f, 8f, 0f, true, true, 12.38f, 10.14f)
                close()
            }
        }.build()
        return _CurrencyJpy!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyJpy: ImageVector? = null
