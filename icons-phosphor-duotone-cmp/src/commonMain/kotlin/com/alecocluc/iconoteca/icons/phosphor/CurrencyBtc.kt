package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyBtc: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 160f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(80f)
                verticalLineTo(48f)
                horizontalLineToRelative(60f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                horizontalLineToRelative(12f)
                arcTo(40f, 40f, 0f, false, true, 192f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.48f, 115.7f)
                arcTo(44f, 44f, 0f, false, false, 144f, 40.19f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(112f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineTo(192f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(208f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(208f)
                horizontalLineToRelative(8f)
                arcToRelative(48f, 48f, 0f, false, false, 18.48f, -92.3f)
                close()
                moveTo(88f, 56f)
                horizontalLineToRelative(52f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                horizontalLineTo(88f)
                close()
                moveToRelative(64f, 136f)
                horizontalLineTo(88f)
                verticalLineTo(128f)
                horizontalLineToRelative(64f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                close()
            }
        }.build()
        return _CurrencyBtc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyBtc: ImageVector? = null
