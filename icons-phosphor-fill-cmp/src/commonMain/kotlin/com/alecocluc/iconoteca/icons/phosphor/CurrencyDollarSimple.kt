package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyDollarSimple: ImageVector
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
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(20f, 168f)
                horizontalLineTo(136f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                horizontalLineTo(116f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                horizontalLineToRelative(4f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(4f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(116f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                horizontalLineToRelative(32f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
            }
        }.build()
        return _CurrencyDollarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollarSimple: ImageVector? = null
