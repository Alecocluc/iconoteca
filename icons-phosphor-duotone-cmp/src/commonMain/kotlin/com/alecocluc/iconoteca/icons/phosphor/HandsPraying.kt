package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandsPraying: ImageVector
    get() {
        if (_HandsPraying != null) {
            return _HandsPraying!!
        }
        _HandsPraying = ImageVector.Builder(
            name = "HandsPraying",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(229.66f, 197f)
                lineTo(197f, 229.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                lineToRelative(-18.35f, -18.35f)
                lineToRelative(44f, -44f)
                lineToRelative(18.35f, 18.35f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 197f)
                close()
                moveTo(26.34f, 185.66f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.31f)
                lineTo(59f, 229.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 0f)
                lineToRelative(18.35f, -18.35f)
                lineToRelative(-44f, -44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.32f, 180f)
                lineToRelative(-36.24f, -36.25f)
                lineTo(162.62f, 23.46f)
                arcTo(21.76f, 21.76f, 0f, false, false, 128f, 12.93f)
                arcTo(21.76f, 21.76f, 0f, false, false, 93.38f, 23.46f)
                lineTo(56.92f, 143.76f)
                lineTo(20.68f, 180f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.62f)
                lineToRelative(32.69f, 32.69f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineTo(124.28f, 187f)
                arcToRelative(40.68f, 40.68f, 0f, false, false, 3.72f, -4.29f)
                arcToRelative(40.68f, 40.68f, 0f, false, false, 3.72f, 4.29f)
                lineTo(180f, 235.32f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(32.69f, -32.69f)
                arcTo(16f, 16f, 0f, false, false, 235.32f, 180f)
                close()
                moveTo(64.68f, 224f)
                lineTo(32f, 191.32f)
                lineToRelative(12.69f, -12.69f)
                lineToRelative(32.69f, 32.69f)
                close()
                moveTo(120f, 158.75f)
                arcToRelative(23.85f, 23.85f, 0f, false, true, -7f, 17f)
                lineTo(88.68f, 200f)
                lineTo(56f, 167.32f)
                lineToRelative(13.65f, -13.66f)
                arcToRelative(8f, 8f, 0f, false, false, 2f, -3.34f)
                lineToRelative(37f, -122.22f)
                arcTo(5.78f, 5.78f, 0f, false, true, 120f, 29.78f)
                close()
                moveToRelative(23f, 17f)
                arcToRelative(23.85f, 23.85f, 0f, false, true, -7f, -17f)
                verticalLineToRelative(-129f)
                arcToRelative(5.78f, 5.78f, 0f, false, true, 11.31f, -1.68f)
                lineToRelative(37f, 122.22f)
                arcToRelative(8f, 8f, 0f, false, false, 2f, 3.34f)
                lineToRelative(14.49f, 14.49f)
                lineToRelative(-33.4f, 32f)
                close()
                moveTo(191.32f, 224f)
                lineToRelative(-12.56f, -12.57f)
                lineToRelative(33.39f, -32f)
                lineTo(224f, 191.32f)
                close()
            }
        }.build()
        return _HandsPraying!!
    }

@Suppress("ObjectPropertyName")
private var _HandsPraying: ImageVector? = null
