package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyNgn: ImageVector
    get() {
        if (_CurrencyNgn != null) {
            return _CurrencyNgn!!
        }
        _CurrencyNgn = ImageVector.Builder(
            name = "CurrencyNgn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 93.63f)
                lineTo(110.61f, 120f)
                horizontalLineTo(88f)
                close()
                moveToRelative(80f, 68.74f)
                verticalLineTo(136f)
                horizontalLineTo(145.39f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineToRelative(-8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineTo(131.68f)
                lineTo(86.07f, 66.79f)
                arcTo(8f, 8f, 0f, false, false, 72f, 72f)
                verticalLineToRelative(48f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(36.32f)
                lineToRelative(45.61f, 53.21f)
                arcTo(8f, 8f, 0f, false, false, 176f, 192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(136f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, false, 200f, 128f)
                close()
            }
        }.build()
        return _CurrencyNgn!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyNgn: ImageVector? = null
