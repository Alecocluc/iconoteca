package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyJpy: ImageVector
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
                moveTo(204.64f, 51.8f)
                lineToRelative(-64f, 78.2f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(134f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(134f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(42f)
                verticalLineTo(142f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(35.34f)
                lineToRelative(-64f, -78.2f)
                arcToRelative(6f, 6f, 0f, true, true, 9.28f, -7.6f)
                lineTo(128f, 126.53f)
                lineTo(195.36f, 44.2f)
                arcToRelative(6f, 6f, 0f, false, true, 9.28f, 7.6f)
                close()
            }
        }.build()
        return _CurrencyJpy!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyJpy: ImageVector? = null
