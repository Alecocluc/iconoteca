package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyCircleDollar: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(38f, -70f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(36f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                horizontalLineTo(116f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, -52f)
                horizontalLineToRelative(6f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(82f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(116f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                horizontalLineToRelative(24f)
                arcTo(26f, 26f, 0f, false, true, 166f, 148f)
                close()
            }
        }.build()
        return _CurrencyCircleDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCircleDollar: ImageVector? = null
