package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandsPraying: ImageVector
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
            ) {
                moveTo(233.9f, 181.42f)
                lineToRelative(-36.59f, -36.6f)
                lineTo(160.71f, 24f)
                arcTo(19.75f, 19.75f, 0f, false, false, 128f, 15.62f)
                arcTo(19.75f, 19.75f, 0f, false, false, 95.29f, 24f)
                lineTo(58.69f, 144.82f)
                lineTo(22.1f, 181.42f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.79f)
                lineTo(54.79f, 233.9f)
                arcToRelative(14f, 14f, 0f, false, false, 19.79f, 0f)
                lineToRelative(48.29f, -48.28f)
                arcToRelative(38f, 38f, 0f, false, false, 5.13f, -6.38f)
                arcToRelative(38f, 38f, 0f, false, false, 5.13f, 6.38f)
                lineToRelative(48.29f, 48.28f)
                arcToRelative(14f, 14f, 0f, false, false, 19.79f, 0f)
                lineToRelative(32.69f, -32.69f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -19.79f)
                close()
                moveToRelative(-167.8f, 44f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(30.58f, 192.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(14.11f, -14.1f)
                lineTo(80.2f, 211.31f)
                close()
                moveToRelative(48.28f, -48.29f)
                lineToRelative(-25.69f, 25.7f)
                lineTo(53.17f, 167.31f)
                lineToRelative(15.07f, -15.07f)
                arcToRelative(6f, 6f, 0f, false, false, 1.5f, -2.5f)
                lineToRelative(37f, -122.22f)
                arcTo(7.78f, 7.78f, 0f, false, true, 122f, 29.78f)
                verticalLineToRelative(129f)
                arcTo(25.83f, 25.83f, 0f, false, true, 114.38f, 177.13f)
                close()
                moveTo(134f, 158.75f)
                verticalLineToRelative(-129f)
                arcToRelative(7.78f, 7.78f, 0f, false, true, 15.22f, -2.26f)
                lineToRelative(37f, 122.22f)
                arcToRelative(6f, 6f, 0f, false, false, 1.5f, 2.5f)
                lineToRelative(15.93f, 15.94f)
                lineToRelative(-36.28f, 34.74f)
                lineToRelative(-25.79f, -25.79f)
                arcTo(25.83f, 25.83f, 0f, false, true, 134f, 158.75f)
                close()
                moveToRelative(91.42f, 34f)
                lineToRelative(-32.69f, 32.69f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-14f, -14f)
                lineToRelative(36.29f, -34.74f)
                lineToRelative(13.24f, 13.23f)
                arcTo(2f, 2f, 0f, false, true, 225.42f, 192.73f)
                close()
            }
        }.build()
        return _HandsPraying!!
    }

@Suppress("ObjectPropertyName")
private var _HandsPraying: ImageVector? = null
