package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ReceiptX: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(208f)
                lineToRelative(-32f, -16f)
                lineToRelative(-32f, 16f)
                lineToRelative(-32f, -16f)
                lineTo(96f, 208f)
                lineTo(64f, 192f)
                lineTo(32f, 208f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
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
                moveToRelative(0f, 155.06f)
                lineToRelative(-20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(160f, 199.06f)
                lineToRelative(-28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(96f, 199.06f)
                lineTo(67.58f, 184.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(40f, 195.06f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
                moveTo(98.34f, 138.34f)
                lineTo(116.69f, 120f)
                lineTo(98.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 108.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(139.31f, 120f)
                lineToRelative(18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 131.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _ReceiptX!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptX: ImageVector? = null
