package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessRook: ImageVector
    get() {
        if (_ChessRook != null) {
            return _ChessRook!!
        }
        _ChessRook = ImageVector.Builder(
            name = "ChessRook",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineTo(0f, 133.5f)
                curveToRelative(0f, 17f, 6.7f, 33.3f, 18.7f, 45.3f)
                lineTo(64f, 224f)
                lineTo(64f, 384f)
                lineTo(7.8f, 454.3f)
                curveTo(2.7f, 460.6f, 0f, 468.4f, 0f, 476.5f)
                curveTo(0f, 496.1f, 15.9f, 512f, 35.5f, 512f)
                lineToRelative(312.9f, 0f)
                curveToRelative(19.6f, 0f, 35.5f, -15.9f, 35.5f, -35.5f)
                curveToRelative(0f, -8.1f, -2.7f, -15.9f, -7.8f, -22.2f)
                lineToRelative(-56.2f, -70.3f)
                lineToRelative(0f, -160f)
                lineToRelative(45.3f, -45.3f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(384f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(320f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(176f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -32f)
                curveTo(96f, 14.3f, 81.7f, 0f, 64f, 0f)
                lineTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
