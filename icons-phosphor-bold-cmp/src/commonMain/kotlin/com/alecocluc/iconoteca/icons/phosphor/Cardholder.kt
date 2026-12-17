package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cardholder: ImageVector
    get() {
        if (_Cardholder != null) {
            return _Cardholder!!
        }
        _Cardholder = ImageVector.Builder(
            name = "Cardholder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(28f, 28f, 0f, false, false, 20f, 72f)
                verticalLineTo(184f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 208f, 44f)
                close()
                moveTo(48f, 68f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(88f)
                horizontalLineTo(167.19f)
                arcToRelative(20f, 20f, 0f, false, false, -19.59f, 16f)
                arcToRelative(20f, 20f, 0f, false, true, -39.2f, 0f)
                arcTo(20f, 20f, 0f, false, false, 88.81f, 88f)
                horizontalLineTo(44f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 48f, 68f)
                close()
                moveTo(208f, 188f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(112f)
                horizontalLineTo(85.66f)
                arcToRelative(44f, 44f, 0f, false, false, 84.68f, 0f)
                horizontalLineTo(212f)
                verticalLineToRelative(72f)
                arcTo(4f, 4f, 0f, false, true, 208f, 188f)
                close()
            }
        }.build()
        return _Cardholder!!
    }

@Suppress("ObjectPropertyName")
private var _Cardholder: ImageVector? = null
