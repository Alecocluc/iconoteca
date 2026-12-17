package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyGbp: ImageVector
    get() {
        if (_CurrencyGbp != null) {
            return _CurrencyGbp!!
        }
        _CurrencyGbp = ImageVector.Builder(
            name = "CurrencyGbp",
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
                moveToRelative(40f, 168f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(136f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(96f)
                arcToRelative(40f, 40f, 0f, false, true, 60f, -34.64f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 13.85f)
                arcTo(24f, 24f, 0f, false, false, 120f, 96f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(120f)
                verticalLineToRelative(20f)
                arcToRelative(35.79f, 35.79f, 0f, false, true, -6.08f, 20f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _CurrencyGbp!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyGbp: ImageVector? = null
