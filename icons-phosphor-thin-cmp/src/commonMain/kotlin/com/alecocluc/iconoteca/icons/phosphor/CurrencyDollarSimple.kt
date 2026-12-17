package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyDollarSimple: ImageVector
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
                moveTo(196f, 168f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(104f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(48f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                horizontalLineTo(112f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, -88f)
                horizontalLineToRelative(12f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(12f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineTo(112f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 72f)
                horizontalLineToRelative(40f)
                arcTo(44.05f, 44.05f, 0f, false, true, 196f, 168f)
                close()
            }
        }.build()
        return _CurrencyDollarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollarSimple: ImageVector? = null
