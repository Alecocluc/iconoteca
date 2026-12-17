package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ReceiptX: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 5.79f, 3.58f)
                lineTo(64f, 196.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(128f, 196.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(192f, 196.47f)
                lineToRelative(30.21f, 15.11f)
                arcTo(4.05f, 4.05f, 0f, false, false, 224f, 212f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 157.53f)
                lineToRelative(-26.21f, -13.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(160f, 203.53f)
                lineToRelative(-30.21f, -15.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(96f, 203.53f)
                lineTo(65.79f, 188.42f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(36f, 201.53f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(154.83f, 98.83f)
                lineTo(133.66f, 120f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 125.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(122.34f, 120f)
                lineTo(101.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 114.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ReceiptX!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptX: ImageVector? = null
