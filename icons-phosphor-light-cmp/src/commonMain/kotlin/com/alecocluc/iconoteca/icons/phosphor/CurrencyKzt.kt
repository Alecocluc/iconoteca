package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyKzt: ImageVector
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
            ) {
                moveTo(206f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(102f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 96f)
                close()
                moveTo(56f, 62f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _CurrencyKzt!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKzt: ImageVector? = null
