package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyJpy: ImageVector
    get() {
        if (_CurrencyJpy != null) {
            return _CurrencyJpy!!
        }
        _CurrencyJpy = ImageVector.Builder(
            name = "CurrencyJpy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.29f, 55.6f)
                lineToRelative(-56f, 68.4f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(36f)
                verticalLineTo(148f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(22.68f)
                lineToRelative(-56f, -68.4f)
                arcTo(12f, 12f, 0f, true, true, 65.29f, 40.4f)
                lineTo(128f, 117.05f)
                lineTo(190.71f, 40.4f)
                arcToRelative(12f, 12f, 0f, true, true, 18.58f, 15.2f)
                close()
            }
        }.build()
        return _CurrencyJpy!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyJpy: ImageVector? = null
