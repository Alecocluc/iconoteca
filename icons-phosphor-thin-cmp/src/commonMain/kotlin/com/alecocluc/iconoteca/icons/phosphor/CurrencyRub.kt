package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyRub: ImageVector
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
                moveTo(148f, 36f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(140f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(84f)
                verticalLineToRelative(24f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(84f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(92f)
                verticalLineTo(148f)
                horizontalLineToRelative(56f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, -112f)
                close()
                moveToRelative(0f, 104f)
                horizontalLineTo(92f)
                verticalLineTo(44f)
                horizontalLineToRelative(56f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, 96f)
                close()
            }
        }.build()
        return _CurrencyRub!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRub: ImageVector? = null
