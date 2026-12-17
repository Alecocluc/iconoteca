package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyDollar: ImageVector
    get() {
        if (_CurrencyDollar != null) {
            return _CurrencyDollar!!
        }
        _CurrencyDollar = ImageVector.Builder(
            name = "CurrencyDollar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 116f)
                horizontalLineTo(140f)
                verticalLineTo(60f)
                horizontalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -52f, -52f)
                horizontalLineToRelative(-4f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(-4f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(56f)
                horizontalLineTo(104f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(220f)
                horizontalLineToRelative(12f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -56f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(56f)
                close()
                moveToRelative(40f, 80f)
                horizontalLineTo(140f)
                verticalLineTo(140f)
                horizontalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
            }
        }.build()
        return _CurrencyDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollar: ImageVector? = null
