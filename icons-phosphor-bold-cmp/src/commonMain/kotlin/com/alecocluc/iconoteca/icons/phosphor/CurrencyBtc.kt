package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyBtc: ImageVector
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
                moveTo(177.08f, 114.46f)
                arcTo(48f, 48f, 0f, false, false, 152f, 37.52f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(112f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineTo(188f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(88f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(212f)
                arcToRelative(52f, 52f, 0f, false, false, 25.08f, -97.54f)
                close()
                moveTo(164f, 84f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(92f)
                verticalLineTo(60f)
                horizontalLineToRelative(48f)
                arcTo(24f, 24f, 0f, false, true, 164f, 84f)
                close()
                moveTo(152f, 188f)
                horizontalLineTo(92f)
                verticalLineTo(132f)
                horizontalLineToRelative(60f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
            }
        }.build()
        return _CurrencyBtc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyBtc: ImageVector? = null
