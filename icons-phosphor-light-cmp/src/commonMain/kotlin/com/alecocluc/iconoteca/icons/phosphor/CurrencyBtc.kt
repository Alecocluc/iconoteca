package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyBtc: ImageVector
    get() {
        if (_CurrencyBtc != null) {
            return _CurrencyBtc!!
        }
        _CurrencyBtc = ImageVector.Builder(
            name = "CurrencyBtc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166.69f, 116.41f)
                arcTo(42f, 42f, 0f, false, false, 142f, 42.05f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(110f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(74f)
                verticalLineTo(194f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(98f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(10f)
                arcToRelative(46f, 46f, 0f, false, false, 14.69f, -89.59f)
                close()
                moveTo(170f, 84f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                horizontalLineTo(86f)
                verticalLineTo(54f)
                horizontalLineToRelative(54f)
                arcTo(30f, 30f, 0f, false, true, 170f, 84f)
                close()
                moveTo(152f, 194f)
                horizontalLineTo(86f)
                verticalLineTo(126f)
                horizontalLineToRelative(66f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                close()
            }
        }.build()
        return _CurrencyBtc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyBtc: ImageVector? = null
