package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sneaker: ImageVector
    get() {
        if (_Sneaker != null) {
            return _Sneaker!!
        }
        _Sneaker = ImageVector.Builder(
            name = "Sneaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.38f, 132.91f)
                lineToRelative(-60.72f, -20.24f)
                arcTo(28f, 28f, 0f, false, true, 150f, 97.53f)
                lineTo(126.69f, 43.12f)
                arcToRelative(12f, 12f, 0f, false, false, -15.07f, -6.4f)
                lineTo(35.9f, 64.25f)
                arcTo(12f, 12f, 0f, false, false, 28f, 75.53f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(167.06f)
                arcTo(36f, 36f, 0f, false, false, 227.38f, 132.91f)
                close()
                moveTo(38.63f, 71.77f)
                lineToRelative(75.72f, -27.53f)
                arcToRelative(3.84f, 3.84f, 0f, false, true, 1.37f, -0.24f)
                arcToRelative(4f, 4f, 0f, false, true, 3.63f, 2.32f)
                lineTo(128.17f, 67f)
                lineToRelative(-25.54f, 9.29f)
                arcTo(4f, 4f, 0f, false, false, 104f, 84f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.37f, -0.24f)
                lineToRelative(25.95f, -9.44f)
                lineToRelative(7.89f, 18.44f)
                lineToRelative(-20.58f, 7.48f)
                arcTo(4f, 4f, 0f, false, false, 120f, 108f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.37f, -0.24f)
                lineToRelative(21f, -7.64f)
                lineToRelative(0.25f, 0.6f)
                arcToRelative(36.11f, 36.11f, 0f, false, false, 13.52f, 15.7f)
                lineToRelative(-21.5f, 7.82f)
                arcTo(4f, 4f, 0f, false, false, 136f, 132f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.37f, -0.24f)
                lineToRelative(29.3f, -10.66f)
                lineToRelative(58.18f, 19.4f)
                arcToRelative(28f, 28f, 0f, false, true, 19f, 23.5f)
                horizontalLineTo(36f)
                verticalLineTo(75.53f)
                arcTo(4f, 4f, 0f, false, true, 38.63f, 71.77f)
                close()
                moveTo(240f, 196f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(172f)
                horizontalLineTo(244f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 240f, 196f)
                close()
            }
        }.build()
        return _Sneaker!!
    }

@Suppress("ObjectPropertyName")
private var _Sneaker: ImageVector? = null
