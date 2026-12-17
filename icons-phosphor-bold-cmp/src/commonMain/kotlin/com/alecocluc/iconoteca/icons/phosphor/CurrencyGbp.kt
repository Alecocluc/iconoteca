package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyGbp: ImageVector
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
                moveTo(196f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(4f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(140f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(84f)
                verticalLineTo(84f)
                arcToRelative(56f, 56f, 0f, false, true, 91.63f, -43.21f)
                arcTo(12f, 12f, 0f, false, true, 160.35f, 59.3f)
                arcTo(31.66f, 31.66f, 0f, false, false, 140f, 52f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(108f)
                verticalLineToRelative(32f)
                arcToRelative(47.74f, 47.74f, 0f, false, true, -6.44f, 24f)
                horizontalLineTo(184f)
                arcTo(12f, 12f, 0f, false, true, 196f, 208f)
                close()
            }
        }.build()
        return _CurrencyGbp!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyGbp: ImageVector? = null
