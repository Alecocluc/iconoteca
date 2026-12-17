package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyEur: ImageVector
    get() {
        if (_CurrencyEur != null) {
            return _CurrencyEur!!
        }
        _CurrencyEur = ImageVector.Builder(
            name = "CurrencyEur",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.47f, 193.66f)
                arcToRelative(6f, 6f, 0f, false, true, -0.47f, 8.48f)
                arcTo(78f, 78f, 0f, false, true, 58.25f, 150f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(58f)
                verticalLineTo(118f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(58.25f)
                arcTo(78f, 78f, 0f, false, true, 188f, 53.86f)
                arcToRelative(6f, 6f, 0f, false, true, -8f, 9f)
                arcTo(66f, 66f, 0f, false, false, 70.29f, 106f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(70f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(70.29f)
                arcTo(66f, 66f, 0f, false, false, 180f, 193.2f)
                arcTo(6f, 6f, 0f, false, true, 188.47f, 193.66f)
                close()
            }
        }.build()
        return _CurrencyEur!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEur: ImageVector? = null
