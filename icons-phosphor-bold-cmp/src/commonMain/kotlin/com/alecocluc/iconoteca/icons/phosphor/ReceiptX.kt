package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ReceiptX: ImageVector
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
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 17.37f, 10.73f)
                lineTo(64f, 205.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(128f, 205.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(192f, 205.42f)
                lineToRelative(26.63f, 13.31f)
                arcTo(12f, 12f, 0f, false, false, 236f, 208f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 152.58f)
                lineToRelative(-14.63f, -7.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(160f, 194.58f)
                lineToRelative(-26.63f, -13.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(96f, 194.58f)
                lineTo(69.37f, 181.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(44f, 188.58f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(95.51f, 135.51f)
                lineTo(111f, 120f)
                lineTo(95.51f, 104.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 103f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(145f, 120f)
                lineToRelative(15.52f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 137f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                close()
            }
        }.build()
        return _ReceiptX!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptX: ImageVector? = null
