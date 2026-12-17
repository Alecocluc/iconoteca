package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyGbp: ImageVector
    get() {
        if (_CurrencyGbp != null) {
            return _CurrencyGbp!!
        }
        _CurrencyGbp = ImageVector.Builder(
            name = "CurrencyGbp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(4f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(132f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(92f)
                verticalLineTo(84f)
                arcToRelative(48f, 48f, 0f, false, true, 78.53f, -37f)
                arcToRelative(4f, 4f, 0f, true, true, -5.09f, 6.17f)
                arcTo(40f, 40f, 0f, false, false, 100f, 84f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(100f)
                verticalLineToRelative(40f)
                arcToRelative(40f, 40f, 0f, false, true, -16f, 32f)
                horizontalLineTo(184f)
                arcTo(4f, 4f, 0f, false, true, 188f, 208f)
                close()
            }
        }.build()
        return _CurrencyGbp!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyGbp: ImageVector? = null
