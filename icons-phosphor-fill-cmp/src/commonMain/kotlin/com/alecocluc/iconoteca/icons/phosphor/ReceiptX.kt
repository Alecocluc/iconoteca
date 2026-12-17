package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ReceiptX: ImageVector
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.15f)
                lineTo(64f, 200.94f)
                lineToRelative(28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(128f, 200.94f)
                lineToRelative(28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(192f, 200.94f)
                lineToRelative(28.42f, 14.21f)
                arcTo(8f, 8f, 0f, false, false, 232f, 208f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(-58.34f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 131.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(116.69f, 120f)
                lineTo(98.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 108.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(139.31f, 120f)
                close()
            }
        }.build()
        return _ReceiptX!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptX: ImageVector? = null
