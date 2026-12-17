package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyDollarSimple: ImageVector
    get() {
        if (_CurrencyDollarSimple != null) {
            return _CurrencyDollarSimple!!
        }
        _CurrencyDollarSimple = ImageVector.Builder(
            name = "CurrencyDollarSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 168f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(220f)
                horizontalLineTo(104f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(48f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                horizontalLineTo(112f)
                arcToRelative(52f, 52f, 0f, false, true, 0f, -104f)
                horizontalLineToRelative(4f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(4f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, 52f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(112f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineToRelative(40f)
                arcTo(52.06f, 52.06f, 0f, false, true, 204f, 168f)
                close()
            }
        }.build()
        return _CurrencyDollarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollarSimple: ImageVector? = null
