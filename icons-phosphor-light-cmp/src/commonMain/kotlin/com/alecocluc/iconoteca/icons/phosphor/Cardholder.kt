package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cardholder: ImageVector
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
                moveTo(208f, 50f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 72f)
                verticalLineTo(184f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(72f)
                arcTo(22f, 22f, 0f, false, false, 208f, 50f)
                close()
                moveTo(38f, 94f)
                horizontalLineTo(218f)
                verticalLineToRelative(20f)
                horizontalLineTo(167.19f)
                arcToRelative(14f, 14f, 0f, false, false, -13.71f, 11.21f)
                arcToRelative(26f, 26f, 0f, false, true, -51f, 0f)
                arcTo(14f, 14f, 0f, false, false, 88.81f, 114f)
                horizontalLineTo(38f)
                close()
                moveTo(48f, 62f)
                horizontalLineTo(208f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(82f)
                horizontalLineTo(38f)
                verticalLineTo(72f)
                arcTo(10f, 10f, 0f, false, true, 48f, 62f)
                close()
                moveTo(208f, 194f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(126f)
                horizontalLineTo(88.81f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.59f)
                arcToRelative(38f, 38f, 0f, false, false, 74.48f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 1.95f, -1.59f)
                horizontalLineTo(218f)
                verticalLineToRelative(58f)
                arcTo(10f, 10f, 0f, false, true, 208f, 194f)
                close()
            }
        }.build()
        return _Cardholder!!
    }

@Suppress("ObjectPropertyName")
private var _Cardholder: ImageVector? = null
