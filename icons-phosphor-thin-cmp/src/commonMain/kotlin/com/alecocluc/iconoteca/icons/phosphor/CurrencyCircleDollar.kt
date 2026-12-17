package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyCircleDollar: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(36f, -72f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(36f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                horizontalLineTo(116f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, -48f)
                horizontalLineToRelative(8f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(116f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 32f)
                horizontalLineToRelative(24f)
                arcTo(24f, 24f, 0f, false, true, 164f, 148f)
                close()
            }
        }.build()
        return _CurrencyCircleDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCircleDollar: ImageVector? = null
