package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyJpy: ImageVector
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
                moveTo(203.1f, 50.53f)
                lineTo(136.44f, 132f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(132f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(132f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(44f)
                verticalLineTo(140f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(39.56f)
                lineTo(52.9f, 50.53f)
                arcToRelative(4f, 4f, 0f, false, true, 6.2f, -5.06f)
                lineTo(128f, 129.68f)
                lineToRelative(68.9f, -84.21f)
                arcToRelative(4f, 4f, 0f, true, true, 6.2f, 5.06f)
                close()
            }
        }.build()
        return _CurrencyJpy!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyJpy: ImageVector? = null
