package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyGbp: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 208f)
                horizontalLineTo(60f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(84f)
                arcToRelative(44f, 44f, 0f, false, true, 72f, -33.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(136f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(88f)
                verticalLineTo(84f)
                arcToRelative(52f, 52f, 0f, false, true, 85.08f, -40.12f)
                arcTo(8f, 8f, 0f, true, true, 162.9f, 56.22f)
                arcTo(36f, 36f, 0f, false, false, 104f, 84f)
                verticalLineToRelative(36f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                verticalLineToRelative(36f)
                arcToRelative(43.82f, 43.82f, 0f, false, true, -10.08f, 28f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, true, 192f, 208f)
                close()
            }
        }.build()
        return _CurrencyGbp!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyGbp: ImageVector? = null
