package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyEur: ImageVector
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
            ) {
                moveTo(192.94f, 189.66f)
                arcToRelative(12f, 12f, 0f, false, true, -0.94f, 17f)
                arcTo(84f, 84f, 0f, false, true, 53.55f, 160f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(52f)
                verticalLineTo(120f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(53.55f)
                arcTo(84f, 84f, 0f, false, true, 192f, 49.39f)
                arcToRelative(12f, 12f, 0f, false, true, -16f, 17.89f)
                arcTo(60f, 60f, 0f, false, false, 78.18f, 96f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(76f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(78.18f)
                arcTo(60f, 60f, 0f, false, false, 176f, 188.72f)
                arcTo(12f, 12f, 0f, false, true, 192.94f, 189.66f)
                close()
            }
        }.build()
        return _CurrencyEur!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEur: ImageVector? = null
