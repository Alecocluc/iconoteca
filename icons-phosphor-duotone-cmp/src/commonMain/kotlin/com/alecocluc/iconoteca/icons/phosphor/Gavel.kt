package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(149.66f, 45.66f)
                lineToRelative(-64f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(64f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(16f, 16f)
                arcTo(8f, 8f, 0f, false, true, 149.66f, 45.66f)
                close()
                moveToRelative(88f, 76.68f)
                lineToRelative(-16f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(64f, -64f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.32f, 116.69f)
                lineToRelative(-16f, -16f)
                arcToRelative(16f, 16f, 0f, false, false, -20.84f, -1.53f)
                lineTo(156.84f, 49.52f)
                arcToRelative(16f, 16f, 0f, false, false, -1.52f, -20.84f)
                lineToRelative(-16f, -16f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.63f)
                lineToRelative(16f, 16f)
                arcToRelative(16f, 16f, 0f, false, false, 20.83f, 1.52f)
                lineTo(96.69f, 124f)
                lineTo(31.31f, 189.38f)
                arcTo(25f, 25f, 0f, false, false, 66.63f, 224.7f)
                lineTo(132f, 159.32f)
                lineToRelative(7.17f, 7.16f)
                arcToRelative(16f, 16f, 0f, false, false, 1.52f, 20.84f)
                lineToRelative(16f, 16f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(64f, -64f)
                arcTo(16f, 16f, 0f, false, false, 243.32f, 116.69f)
                close()
                moveTo(80f, 104f)
                lineTo(64f, 88f)
                lineToRelative(64f, -64f)
                lineToRelative(16f, 16f)
                close()
                moveTo(55.32f, 213.38f)
                arcToRelative(9f, 9f, 0f, false, true, -12.69f, 0f)
                arcToRelative(9f, 9f, 0f, false, true, 0f, -12.68f)
                lineTo(108f, 135.32f)
                lineTo(120.69f, 148f)
                close()
                moveTo(101f, 105.66f)
                lineTo(145.66f, 61f)
                lineTo(195f, 110.34f)
                lineTo(150.35f, 155f)
                close()
                moveTo(168f, 192f)
                lineToRelative(-16f, -16f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(0f)
                lineToRelative(56f, -56f)
                horizontalLineToRelative(0f)
                lineToRelative(4f, -4f)
                lineToRelative(16f, 16f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
