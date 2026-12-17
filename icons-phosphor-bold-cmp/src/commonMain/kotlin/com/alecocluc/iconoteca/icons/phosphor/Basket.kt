package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Basket: ImageVector
    get() {
        if (_Basket != null) {
            return _Basket!!
        }
        _Basket = ImageVector.Builder(
            name = "Basket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 128f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(243.82f, 98.64f)
                lineTo(230f, 202.64f)
                arcTo(20.06f, 20.06f, 0f, false, true, 210.13f, 220f)
                horizontalLineTo(45.87f)
                arcTo(20.07f, 20.07f, 0f, false, true, 26f, 202.65f)
                lineToRelative(-13.86f, -104f)
                arcTo(20f, 20f, 0f, false, true, 32f, 76f)
                horizontalLineTo(66.55f)
                lineTo(119f, 16.1f)
                arcToRelative(12f, 12f, 0f, false, true, 18.06f, 0f)
                lineTo(189.45f, 76f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, true, 19.81f, 22.64f)
                close()
                moveTo(98.45f, 76f)
                horizontalLineToRelative(59.11f)
                lineTo(128f, 42.22f)
                close()
                moveToRelative(121f, 24f)
                horizontalLineTo(36.57f)
                lineToRelative(12.8f, 96f)
                horizontalLineTo(206.63f)
                close()
                moveToRelative(-51.37f, 26.81f)
                lineToRelative(-4f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 10.75f, 13.13f)
                curveToRelative(0.4f, 0f, 0.81f, 0.06f, 1.21f, 0.06f)
                arcToRelative(12f, 12f, 0f, false, false, 11.92f, -10.81f)
                lineToRelative(4f, -40f)
                arcToRelative(12f, 12f, 0f, true, false, -23.88f, -2.38f)
                close()
                moveToRelative(-80.12f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -23.88f, 2.38f)
                lineToRelative(4f, 40f)
                arcTo(12f, 12f, 0f, false, false, 80f, 180f)
                curveToRelative(0.39f, 0f, 0.8f, 0f, 1.2f, -0.06f)
                arcToRelative(12f, 12f, 0f, false, false, 10.75f, -13.13f)
                close()
            }
        }.build()
        return _Basket!!
    }

@Suppress("ObjectPropertyName")
private var _Basket: ImageVector? = null
