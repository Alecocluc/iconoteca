package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cardholder: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 72f)
                verticalLineToRelative(48f)
                horizontalLineTo(167.19f)
                arcToRelative(8f, 8f, 0f, false, false, -7.83f, 6.4f)
                arcToRelative(32f, 32f, 0f, false, true, -62.72f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -7.83f, -6.4f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 48f, 56f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 48f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 72f)
                verticalLineTo(184f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(72f)
                arcTo(24f, 24f, 0f, false, false, 208f, 48f)
                close()
                moveTo(40f, 96f)
                horizontalLineTo(216f)
                verticalLineToRelative(16f)
                horizontalLineTo(167.19f)
                arcToRelative(16f, 16f, 0f, false, false, -15.67f, 12.81f)
                arcToRelative(24f, 24f, 0f, false, true, -47f, 0f)
                arcTo(16f, 16f, 0f, false, false, 88.81f, 112f)
                horizontalLineTo(40f)
                close()
                moveToRelative(8f, -32f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 48f, 64f)
                close()
                moveTo(208f, 192f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(128f)
                horizontalLineTo(88.8f)
                arcToRelative(40f, 40f, 0f, false, false, 78.39f, 0f)
                horizontalLineTo(216f)
                verticalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, true, 208f, 192f)
                close()
            }
        }.build()
        return _Cardholder!!
    }

@Suppress("ObjectPropertyName")
private var _Cardholder: ImageVector? = null
