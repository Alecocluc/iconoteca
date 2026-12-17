package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyCny: ImageVector
    get() {
        if (_CurrencyCny != null) {
            return _CurrencyCny!!
        }
        _CurrencyCny = ImageVector.Builder(
            name = "CurrencyCny",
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
                moveTo(80f, 72f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveTo(200f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(168f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(128f)
                horizontalLineTo(119.48f)
                arcToRelative(64.31f, 64.31f, 0f, false, true, -54.35f, 55.35f)
                arcToRelative(7.28f, 7.28f, 0f, false, true, -1.14f, 0.08f)
                arcToRelative(8f, 8f, 0f, false, true, -1.12f, -15.92f)
                arcTo(48.23f, 48.23f, 0f, false, false, 103.31f, 128f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(152f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _CurrencyCny!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCny: ImageVector? = null
