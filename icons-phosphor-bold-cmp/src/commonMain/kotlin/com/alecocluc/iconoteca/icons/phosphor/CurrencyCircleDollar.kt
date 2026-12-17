package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyCircleDollar: ImageVector
    get() {
        if (_CurrencyCircleDollar != null) {
            return _CurrencyCircleDollar!!
        }
        _CurrencyCircleDollar = ImageVector.Builder(
            name = "CurrencyCircleDollar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(44f, -64f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(116f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(116f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcTo(32f, 32f, 0f, false, true, 172f, 148f)
                close()
            }
        }.build()
        return _CurrencyCircleDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCircleDollar: ImageVector? = null
