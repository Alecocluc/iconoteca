package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyInr: ImageVector
    get() {
        if (_CurrencyInr != null) {
            return _CurrencyInr!!
        }
        _CurrencyInr = ImageVector.Builder(
            name = "CurrencyInr",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(163.42f)
                arcToRelative(57f, 57f, 0f, false, true, 0.58f, 8f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                horizontalLineTo(82.35f)
                lineToRelative(80.34f, 73f)
                arcToRelative(4f, 4f, 0f, true, true, -5.38f, 5.92f)
                lineToRelative(-88f, -80f)
                arcTo(4f, 4f, 0f, false, true, 72f, 140f)
                horizontalLineToRelative(36f)
                arcToRelative(48f, 48f, 0f, false, false, 47.32f, -56f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(81.25f)
                arcTo(48.09f, 48.09f, 0f, false, false, 108f, 44f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(136.81f)
                arcToRelative(56.24f, 56.24f, 0f, false, true, 24.85f, 32f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 80f)
                close()
            }
        }.build()
        return _CurrencyInr!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyInr: ImageVector? = null
