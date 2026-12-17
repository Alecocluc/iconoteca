package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyKzt: ImageVector
    get() {
        if (_CurrencyKzt != null) {
            return _CurrencyKzt!!
        }
        _CurrencyKzt = ImageVector.Builder(
            name = "CurrencyKzt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 56f)
                verticalLineTo(96f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(136f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 96f)
                close()
                moveTo(56f, 64f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _CurrencyKzt!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKzt: ImageVector? = null
