package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyGbp: ImageVector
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
                moveTo(190f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(4f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(134f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(90f)
                verticalLineTo(84f)
                arcToRelative(50f, 50f, 0f, false, true, 81.81f, -38.58f)
                arcToRelative(6f, 6f, 0f, true, true, -7.64f, 9.26f)
                arcTo(38f, 38f, 0f, false, false, 102f, 84f)
                verticalLineToRelative(38f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(102f)
                verticalLineToRelative(38f)
                arcToRelative(41.88f, 41.88f, 0f, false, true, -12.63f, 30f)
                horizontalLineTo(184f)
                arcTo(6f, 6f, 0f, false, true, 190f, 208f)
                close()
            }
        }.build()
        return _CurrencyGbp!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyGbp: ImageVector? = null
