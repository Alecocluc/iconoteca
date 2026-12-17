package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lighthouse: ImageVector
    get() {
        if (_Lighthouse != null) {
            return _Lighthouse!!
        }
        _Lighthouse = ImageVector.Builder(
            name = "Lighthouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 84f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(185.23f)
                lineTo(180f, 55.6f)
                arcTo(4f, 4f, 0f, false, false, 178.66f, 53f)
                lineTo(135.78f, 14.87f)
                lineToRelative(-0.1f, -0.09f)
                arcToRelative(12f, 12f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-0.1f, 0.09f)
                lineTo(77.34f, 53f)
                arcTo(4f, 4f, 0f, false, false, 76f, 55.6f)
                lineTo(70.77f, 108f)
                horizontalLineTo(52f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(70f)
                lineToRelative(-9.92f, 98.86f)
                arcTo(12f, 12f, 0f, false, false, 72f, 228f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 11.94f, -13.16f)
                lineTo(186f, 116f)
                horizontalLineToRelative(22f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 208f, 84f)
                close()
                moveTo(125.48f, 20.89f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, 0f)
                lineToRelative(35f, 31.11f)
                horizontalLineToRelative(-75f)
                close()
                moveTo(83.62f, 60f)
                horizontalLineToRelative(88.76f)
                lineToRelative(4.81f, 48f)
                horizontalLineTo(132f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(78.81f)
                close()
                moveTo(187f, 218.69f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -3f, 1.31f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4.36f)
                lineTo(72.39f, 172f)
                horizontalLineTo(183.61f)
                lineTo(188f, 215.62f)
                arcTo(3.93f, 3.93f, 0f, false, true, 187f, 218.69f)
                close()
                moveTo(182.81f, 164f)
                horizontalLineTo(73.19f)
                lineTo(78f, 116f)
                horizontalLineTo(178f)
                close()
            }
        }.build()
        return _Lighthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Lighthouse: ImageVector? = null
