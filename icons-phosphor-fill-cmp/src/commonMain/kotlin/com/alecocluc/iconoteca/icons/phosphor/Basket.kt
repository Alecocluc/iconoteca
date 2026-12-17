package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Basket: ImageVector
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
                moveTo(236f, 85.46f)
                arcTo(16f, 16f, 0f, false, false, 224f, 80f)
                horizontalLineTo(187.63f)
                lineTo(134f, 18.73f)
                arcToRelative(8f, 8f, 0f, false, false, -12f, 0f)
                lineTo(68.37f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16.14f, 98.11f)
                lineTo(30f, 202.12f)
                arcTo(16f, 16f, 0f, false, false, 45.87f, 216f)
                horizontalLineTo(210.13f)
                arcTo(16f, 16f, 0f, false, false, 226f, 202.12f)
                lineToRelative(13.87f, -104f)
                arcTo(16f, 16f, 0f, false, false, 236f, 85.46f)
                close()
                moveTo(81.6f, 184f)
                arcToRelative(7.44f, 7.44f, 0f, false, true, -0.81f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -7.2f)
                lineToRelative(-5.6f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 15.92f, -1.6f)
                lineToRelative(5.6f, 56f)
                arcTo(8f, 8f, 0f, false, true, 81.6f, 184f)
                close()
                moveToRelative(54.4f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(89.63f, 80f)
                lineTo(128f, 36.15f)
                lineTo(166.37f, 80f)
                close()
                moveToRelative(99.13f, 40.8f)
                lineToRelative(-5.6f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -7.95f, 7.2f)
                arcToRelative(7.44f, 7.44f, 0f, false, true, -0.81f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -8.76f)
                lineToRelative(5.6f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 15.92f, 1.6f)
                close()
            }
        }.build()
        return _Basket!!
    }

@Suppress("ObjectPropertyName")
private var _Basket: ImageVector? = null
