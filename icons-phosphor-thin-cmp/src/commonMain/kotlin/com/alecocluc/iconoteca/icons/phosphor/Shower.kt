package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Shower: ImageVector
    get() {
        if (_Shower != null) {
            return _Shower!!
        }
        _Shower = ImageVector.Builder(
            name = "Shower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 236f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 60f, 236f)
                close()
                moveToRelative(24f, -40f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 84f, 196f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 20f, 196f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 52f, 164f)
                close()
                moveTo(252f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(219.31f)
                arcToRelative(4f, 4f, 0f, false, false, -2.82f, 1.17f)
                lineTo(187.73f, 73.93f)
                lineTo(165.86f, 202f)
                arcToRelative(12f, 12f, 0f, false, true, -8.17f, 9.44f)
                arcTo(12.09f, 12.09f, 0f, false, true, 154f, 212f)
                arcToRelative(12f, 12f, 0f, false, true, -8.46f, -3.52f)
                lineToRelative(-98f, -98f)
                arcTo(12f, 12f, 0f, false, true, 54f, 90.14f)
                lineToRelative(128f, -21.87f)
                lineToRelative(28.76f, -28.76f)
                arcTo(11.93f, 11.93f, 0f, false, true, 219.31f, 36f)
                horizontalLineTo(248f)
                arcTo(4f, 4f, 0f, false, true, 252f, 40f)
                close()
                moveTo(179.11f, 76.89f)
                lineTo(55.37f, 98f)
                arcToRelative(4f, 4f, 0f, false, false, -2.19f, 6.78f)
                lineToRelative(98f, 98f)
                arcToRelative(4f, 4f, 0f, false, false, 6.78f, -2.17f)
                close()
            }
        }.build()
        return _Shower!!
    }

@Suppress("ObjectPropertyName")
private var _Shower: ImageVector? = null
