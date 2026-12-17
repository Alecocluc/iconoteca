package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ReceiptX: ImageVector
    get() {
        if (_ReceiptX != null) {
            return _ReceiptX!!
        }
        _ReceiptX = ImageVector.Builder(
            name = "ReceiptX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 8.68f, 5.37f)
                lineTo(64f, 198.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(128f, 198.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(192f, 198.71f)
                lineToRelative(29.32f, 14.66f)
                arcTo(6f, 6f, 0f, false, false, 224f, 214f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 3.15f, -0.9f)
                arcTo(6f, 6f, 0f, false, false, 230f, 208f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 156.29f)
                lineToRelative(-23.32f, -11.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(160f, 201.29f)
                lineToRelative(-29.32f, -14.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(96f, 201.29f)
                lineTo(66.68f, 186.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(38f, 198.29f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-61.76f, -98f)
                lineTo(136.48f, 120f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 128.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(119.52f, 120f)
                lineTo(99.76f, 100.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 111.52f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _ReceiptX!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptX: ImageVector? = null
