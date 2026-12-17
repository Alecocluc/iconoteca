package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyCny: ImageVector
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
                moveTo(58f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(6f, 6f, 0f, false, true, 58f, 64f)
                close()
                moveTo(216f, 170f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(18f)
                horizontalLineTo(176f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(126f)
                horizontalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(98f)
                verticalLineToRelative(10f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, 58f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, 70f, -70f)
                verticalLineTo(126f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(50f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(176f)
                arcTo(6f, 6f, 0f, false, false, 216f, 170f)
                close()
            }
        }.build()
        return _CurrencyCny!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCny: ImageVector? = null
