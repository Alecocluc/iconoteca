package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyEur: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(89.89f)
                arcToRelative(44.25f, 44.25f, 0f, false, false, 72.6f, 18.74f)
                arcToRelative(8f, 8f, 0f, true, true, 11f, 11.6f)
                arcTo(60.22f, 60.22f, 0f, false, true, 73.36f, 152f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(120f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(9.12f)
                arcTo(60.21f, 60.21f, 0f, false, true, 173.51f, 72.52f)
                arcToRelative(8f, 8f, 0f, true, true, -11f, 11.6f)
                arcTo(44.24f, 44.24f, 0f, false, false, 89.56f, 104f)
                close()
            }
        }.build()
        return _CurrencyEur!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEur: ImageVector? = null
