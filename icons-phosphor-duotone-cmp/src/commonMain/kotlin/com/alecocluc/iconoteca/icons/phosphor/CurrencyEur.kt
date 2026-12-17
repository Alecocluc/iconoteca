package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyEur: ImageVector
    get() {
        if (_CurrencyEur != null) {
            return _CurrencyEur!!
        }
        _CurrencyEur = ImageVector.Builder(
            name = "CurrencyEur",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 58.33f)
                verticalLineTo(197.67f)
                arcTo(72f, 72f, 0f, false, true, 64f, 144f)
                verticalLineTo(112f)
                arcTo(72f, 72f, 0f, false, true, 184f, 58.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 192.33f)
                arcToRelative(8f, 8f, 0f, false, true, -0.63f, 11.3f)
                arcTo(80f, 80f, 0f, false, true, 56.4f, 152f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(120f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56.4f)
                arcTo(80f, 80f, 0f, false, true, 189.34f, 52.37f)
                arcTo(8f, 8f, 0f, false, true, 178.66f, 64.3f)
                arcTo(64f, 64f, 0f, false, false, 72.52f, 104f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(72f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(72.52f)
                arcToRelative(64f, 64f, 0f, false, false, 106.14f, 39.71f)
                arcTo(8f, 8f, 0f, false, true, 190f, 192.33f)
                close()
            }
        }.build()
        return _CurrencyEur!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEur: ImageVector? = null
