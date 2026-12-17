package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyKrw: ImageVector
    get() {
        if (_CurrencyKrw != null) {
            return _CurrencyKrw!!
        }
        _CurrencyKrw = ImageVector.Builder(
            name = "CurrencyKrw",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 110.78f)
                lineTo(134.46f, 128f)
                horizontalLineTo(121.54f)
                close()
                moveTo(92f, 161.22f)
                lineTo(98.46f, 144f)
                horizontalLineTo(85.54f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(193.54f)
                lineToRelative(14f, -37.19f)
                arcToRelative(8f, 8f, 0f, false, false, -15f, -5.62f)
                lineToRelative(-16f, 42.81f)
                horizontalLineTo(151.54f)
                lineToRelative(-16f, -42.81f)
                arcToRelative(8f, 8f, 0f, false, false, -15f, 0f)
                lineTo(104.46f, 128f)
                horizontalLineTo(79.54f)
                lineTo(63.49f, 85.19f)
                arcToRelative(8f, 8f, 0f, true, false, -15f, 5.62f)
                lineToRelative(14f, 37.19f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(68.46f)
                lineToRelative(16.05f, 42.81f)
                arcToRelative(8f, 8f, 0f, false, false, 15f, 0f)
                lineTo(115.54f, 144f)
                horizontalLineToRelative(24.92f)
                lineToRelative(16f, 42.81f)
                arcToRelative(8f, 8f, 0f, false, false, 15f, 0f)
                lineToRelative(16f, -42.81f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, false, 216f, 136f)
                close()
                moveToRelative(-52f, 25.22f)
                lineTo(170.46f, 144f)
                horizontalLineTo(157.54f)
                close()
            }
        }.build()
        return _CurrencyKrw!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKrw: ImageVector? = null
