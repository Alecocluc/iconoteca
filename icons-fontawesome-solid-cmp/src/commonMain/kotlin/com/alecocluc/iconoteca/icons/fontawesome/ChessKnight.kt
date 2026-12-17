package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessKnight: ImageVector
    get() {
        if (_ChessKnight != null) {
            return _ChessKnight!!
        }
        _ChessKnight = ImageVector.Builder(
            name = "ChessKnight",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                curveToRelative(106f, 0f, 192f, 86f, 192f, 192f)
                lineToRelative(0f, 133.5f)
                curveToRelative(0f, 17f, -6.8f, 33.2f, -18.7f, 45.2f)
                lineTo(320f, 384f)
                lineTo(370.8f, 434.7f)
                curveToRelative(8.5f, 8.5f, 13.2f, 20f, 13.2f, 32f)
                curveToRelative(0f, 25f, -20.3f, 45.2f, -45.2f, 45.3f)
                lineTo(45.3f, 512f)
                curveToRelative(-25f, 0f, -45.2f, -20.3f, -45.2f, -45.3f)
                curveToRelative(0f, -12f, 4.8f, -23.5f, 13.2f, -32f)
                lineTo(64f, 384f)
                lineTo(64f, 349.4f)
                curveToRelative(0f, -18.7f, 8.2f, -36.4f, 22.3f, -48.6f)
                lineToRelative(89.7f, -76.8f)
                lineToRelative(-48f, 0f)
                lineToRelative(-12.1f, 12.1f)
                curveToRelative(-12.7f, 12.7f, -30f, 19.9f, -48f, 19.9f)
                curveToRelative(-37.5f, 0f, -67.9f, -30.4f, -67.9f, -67.9f)
                lineToRelative(0f, -8.7f)
                curveToRelative(0f, -22.8f, 8.2f, -44.9f, 23.1f, -62.3f)
                lineTo(96f, 32f)
                lineTo(96f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                close()
                moveTo(160f, 72f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                close()
            }
        }.build()
        return _ChessKnight!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKnight: ImageVector? = null
