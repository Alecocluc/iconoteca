package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Envelope: ImageVector
    get() {
        if (_Envelope != null) {
            return _Envelope!!
        }
        _Envelope = ImageVector.Builder(
            name = "Envelope",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                lineToRelative(-96f, 88f)
                lineTo(32f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                close()
                moveToRelative(-96f, 85.15f)
                lineTo(52.57f, 64f)
                horizontalLineTo(203.43f)
                close()
                moveTo(98.71f, 128f)
                lineTo(40f, 181.81f)
                verticalLineTo(74.19f)
                close()
                moveToRelative(11.84f, 10.85f)
                lineToRelative(12f, 11.05f)
                arcToRelative(8f, 8f, 0f, false, false, 10.82f, 0f)
                lineToRelative(12f, -11.05f)
                lineToRelative(58f, 53.15f)
                horizontalLineTo(52.57f)
                close()
                moveTo(157.29f, 128f)
                lineTo(216f, 74.18f)
                verticalLineTo(181.82f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
