package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CurrencyRub: ImageVector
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
                moveTo(148f, 152f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, -120f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(80f)
                verticalLineToRelative(16f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(80f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(96f)
                verticalLineTo(152f)
                close()
                moveTo(96f, 48f)
                horizontalLineToRelative(52f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, 88f)
                horizontalLineTo(96f)
                close()
            }
        }.build()
        return _CurrencyRub!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRub: ImageVector? = null
