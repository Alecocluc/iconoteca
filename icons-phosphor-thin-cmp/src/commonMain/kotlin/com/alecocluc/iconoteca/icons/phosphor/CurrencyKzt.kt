package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyKzt: ImageVector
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
                moveTo(204f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(100f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 96f)
                close()
                moveTo(56f, 60f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _CurrencyKzt!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKzt: ImageVector? = null
