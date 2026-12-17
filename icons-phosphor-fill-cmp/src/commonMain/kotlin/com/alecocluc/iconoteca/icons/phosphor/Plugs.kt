package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Plugs: ImageVector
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
            ) {
                moveTo(149.66f, 149.66f)
                lineTo(131.31f, 168f)
                lineToRelative(18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(132f, 191.31f)
                lineToRelative(-23.31f, 23.32f)
                arcToRelative(32.06f, 32.06f, 0f, false, true, -45.26f, 0f)
                lineToRelative(-5.37f, -5.38f)
                lineToRelative(-28.4f, 28.41f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(28.41f, -28.4f)
                lineToRelative(-5.38f, -5.37f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -45.26f)
                lineTo(64.69f, 124f)
                lineToRelative(-6.35f, -6.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(88f, 124.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(99.31f, 136f)
                lineTo(120f, 156.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(88f, -131.32f)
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
            }
        }.build()
        return _Plugs!!
    }

@Suppress("ObjectPropertyName")
private var _Plugs: ImageVector? = null
