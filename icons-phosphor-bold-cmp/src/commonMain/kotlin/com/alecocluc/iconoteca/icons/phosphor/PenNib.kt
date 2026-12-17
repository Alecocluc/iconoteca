package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PenNib: ImageVector
    get() {
        if (_PenNib != null) {
            return _PenNib!!
        }
        _PenNib = ImageVector.Builder(
            name = "PenNib",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 100.68f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -5.86f, -14.14f)
                lineTo(169.46f, 17.85f)
                arcToRelative(20f, 20f, 0f, false, false, -28.29f, 0f)
                lineTo(113.35f, 45.67f)
                lineTo(56.11f, 67.14f)
                arcTo(20f, 20f, 0f, false, false, 43.4f, 82.58f)
                lineTo(20.16f, 222f)
                arcTo(12f, 12f, 0f, false, false, 32f, 236f)
                arcToRelative(11.9f, 11.9f, 0f, false, false, 2f, -0.16f)
                lineToRelative(139.45f, -23.25f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, 15.44f, -12.7f)
                lineToRelative(21.46f, -57.25f)
                lineToRelative(27.82f, -27.82f)
                arcTo(19.85f, 19.85f, 0f, false, false, 244f, 100.68f)
                close()
                moveTo(167.2f, 189.3f)
                lineTo(67f, 206f)
                lineToRelative(33f, -33f)
                arcToRelative(34f, 34f, 0f, true, false, -17f, -17f)
                lineTo(50f, 189f)
                lineTo(66.7f, 88.8f)
                lineTo(117f, 69.94f)
                lineTo(186.05f, 139f)
                close()
                moveTo(104f, 142f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 104f, 142f)
                close()
                moveToRelative(96f, -23f)
                lineTo(137f, 56f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(63f, 63f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
