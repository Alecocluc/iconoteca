package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Plugs: ImageVector
    get() {
        if (_Plugs != null) {
            return _Plugs!!
        }
        _Plugs = ImageVector.Builder(
            name = "Plugs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(76f, 124f)
                lineToRelative(56f, 56f)
                lineToRelative(-29f, 29f)
                arcToRelative(24f, 24f, 0f, false, true, -33.94f, 0f)
                lineTo(47f, 186.91f)
                arcTo(24f, 24f, 0f, false, true, 47f, 153f)
                close()
                moveTo(209f, 69.09f)
                lineTo(186.91f, 47f)
                arcTo(24f, 24f, 0f, false, false, 153f, 47f)
                lineTo(124f, 76f)
                lineToRelative(56f, 56f)
                lineToRelative(29f, -29f)
                arcTo(24f, 24f, 0f, false, false, 209f, 69.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(149.66f, 138.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(120f, 156.69f)
                lineTo(99.31f, 136f)
                lineToRelative(18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(88f, 124.69f)
                lineTo(69.66f, 106.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(64.69f, 124f)
                lineTo(41.37f, 147.31f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 45.26f)
                lineToRelative(5.38f, 5.37f)
                lineToRelative(-28.41f, 28.4f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(28.4f, -28.41f)
                lineToRelative(5.37f, 5.38f)
                arcToRelative(32f, 32f, 0f, false, false, 45.26f, 0f)
                lineTo(132f, 191.31f)
                lineToRelative(6.34f, 6.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(131.31f, 168f)
                lineToRelative(18.35f, -18.34f)
                arcTo(8f, 8f, 0f, false, false, 149.66f, 138.34f)
                close()
                moveToRelative(-52.29f, 65f)
                arcToRelative(16f, 16f, 0f, false, true, -22.62f, 0f)
                lineTo(52.69f, 181.25f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.62f)
                lineTo(76f, 135.31f)
                lineTo(120.69f, 180f)
                close()
                moveToRelative(140.29f, -185f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-28.4f, 28.41f)
                lineToRelative(-5.37f, -5.38f)
                arcToRelative(32.05f, 32.05f, 0f, false, false, -45.26f, 0f)
                lineTo(124f, 64.69f)
                lineToRelative(-6.34f, -6.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(191.31f, 132f)
                lineToRelative(23.32f, -23.31f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -45.26f)
                lineToRelative(-5.38f, -5.37f)
                lineToRelative(28.41f, -28.4f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 18.34f)
                close()
                moveToRelative(-34.35f, 79f)
                lineTo(180f, 120.69f)
                lineTo(135.31f, 76f)
                lineToRelative(23.32f, -23.31f)
                arcToRelative(16f, 16f, 0f, false, true, 22.62f, 0f)
                lineToRelative(22.06f, 22f)
                arcTo(16f, 16f, 0f, false, true, 203.31f, 97.37f)
                close()
            }
        }.build()
        return _Plugs!!
    }

@Suppress("ObjectPropertyName")
private var _Plugs: ImageVector? = null
