package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cardholder: ImageVector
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
                moveToRelative(-56.48f, 76.81f)
                arcToRelative(24f, 24f, 0f, false, true, -47f, 0f)
                arcTo(16f, 16f, 0f, false, false, 88.81f, 112f)
                horizontalLineTo(40f)
                verticalLineTo(96f)
                horizontalLineTo(216f)
                verticalLineToRelative(16f)
                horizontalLineTo(167.19f)
                arcTo(16f, 16f, 0f, false, false, 151.52f, 124.81f)
                close()
                moveTo(48f, 64f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 48f, 64f)
                close()
            }
        }.build()
        return _Cardholder!!
    }

@Suppress("ObjectPropertyName")
private var _Cardholder: ImageVector? = null
