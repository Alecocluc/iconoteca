package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cardholder: ImageVector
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
                moveTo(208f, 52f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 208f, 52f)
                close()
                moveTo(36f, 92f)
                horizontalLineTo(220f)
                verticalLineToRelative(24f)
                horizontalLineTo(167.19f)
                arcToRelative(12f, 12f, 0f, false, false, -11.75f, 9.6f)
                arcToRelative(28f, 28f, 0f, false, true, -54.88f, 0f)
                arcTo(12f, 12f, 0f, false, false, 88.81f, 116f)
                horizontalLineTo(36f)
                close()
                moveTo(48f, 60f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(84f)
                horizontalLineTo(36f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 48f, 60f)
                close()
                moveTo(208f, 196f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(124f)
                horizontalLineTo(88.81f)
                arcToRelative(4f, 4f, 0f, false, true, 3.91f, 3.2f)
                arcToRelative(36f, 36f, 0f, false, false, 70.56f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 3.91f, -3.2f)
                horizontalLineTo(220f)
                verticalLineToRelative(60f)
                arcTo(12f, 12f, 0f, false, true, 208f, 196f)
                close()
            }
        }.build()
        return _Cardholder!!
    }

@Suppress("ObjectPropertyName")
private var _Cardholder: ImageVector? = null
