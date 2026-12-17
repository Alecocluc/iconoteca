package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyRub: ImageVector
    get() {
        if (_CurrencyRub != null) {
            return _CurrencyRub!!
        }
        _CurrencyRub = ImageVector.Builder(
            name = "CurrencyRub",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 156f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, -128f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 76f, 40f)
                verticalLineToRelative(92f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(76f)
                verticalLineToRelative(16f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(76f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(100f)
                verticalLineTo(156f)
                close()
                moveTo(100f, 52f)
                horizontalLineToRelative(48f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 80f)
                horizontalLineTo(100f)
                close()
            }
        }.build()
        return _CurrencyRub!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRub: ImageVector? = null
