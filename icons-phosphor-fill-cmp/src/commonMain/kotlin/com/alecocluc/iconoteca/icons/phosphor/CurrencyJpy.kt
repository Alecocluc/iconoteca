package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyJpy: ImageVector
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
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(62f, 53.27f)
                lineTo(145.63f, 128f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(144f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(14.37f)
                lineTo(66f, 77.27f)
                arcTo(8f, 8f, 0f, false, true, 78f, 66.73f)
                lineToRelative(50f, 57.12f)
                lineToRelative(50f, -57.12f)
                arcToRelative(8f, 8f, 0f, true, true, 12f, 10.54f)
                close()
            }
        }.build()
        return _CurrencyJpy!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyJpy: ImageVector? = null
