package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyDollarSimple: ImageVector
    get() {
        if (_CurrencyDollarSimple != null) {
            return _CurrencyDollarSimple!!
        }
        _CurrencyDollarSimple = ImageVector.Builder(
            name = "CurrencyDollarSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 168f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(128f)
                verticalLineTo(128f)
                horizontalLineToRelative(24f)
                arcTo(40f, 40f, 0f, false, true, 192f, 168f)
                close()
                moveTo(112f, 48f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, 80f)
                horizontalLineToRelative(16f)
                verticalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 168f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                horizontalLineTo(136f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(216f)
                horizontalLineTo(104f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(48f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                horizontalLineTo(112f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                horizontalLineToRelative(8f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(8f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(112f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineToRelative(40f)
                arcTo(48.05f, 48.05f, 0f, false, true, 200f, 168f)
                close()
            }
        }.build()
        return _CurrencyDollarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollarSimple: ImageVector? = null
