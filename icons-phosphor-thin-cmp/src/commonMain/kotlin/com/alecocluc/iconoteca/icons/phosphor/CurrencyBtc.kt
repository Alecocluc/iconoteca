package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyBtc: ImageVector
    get() {
        if (_CurrencyBtc != null) {
            return _CurrencyBtc!!
        }
        _CurrencyBtc = ImageVector.Builder(
            name = "CurrencyBtc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.27f, 117.21f)
                arcTo(40f, 40f, 0f, false, false, 140f, 44f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(108f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(76f)
                verticalLineTo(196f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(12f)
                arcToRelative(44f, 44f, 0f, false, false, 10.27f, -86.79f)
                close()
                moveTo(84f, 52f)
                horizontalLineToRelative(56f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                horizontalLineTo(84f)
                close()
                moveToRelative(68f, 144f)
                horizontalLineTo(84f)
                verticalLineTo(124f)
                horizontalLineToRelative(68f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
            }
        }.build()
        return _CurrencyBtc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyBtc: ImageVector? = null
