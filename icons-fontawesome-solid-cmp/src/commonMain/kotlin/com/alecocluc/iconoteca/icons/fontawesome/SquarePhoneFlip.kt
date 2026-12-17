package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquarePhoneFlip: ImageVector
    get() {
        if (_SquarePhoneFlip != null) {
            return _SquarePhoneFlip!!
        }
        _SquarePhoneFlip = ImageVector.Builder(
            name = "SquarePhoneFlip",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(232f, 96.7f)
                lineToRelative(2.8f, 0.8f)
                curveToRelative(32.3f, 8.8f, 59.9f, 40.1f, 51.8f, 78.2f)
                curveToRelative(-18.5f, 87.5f, -87.4f, 156.3f, -174.9f, 174.9f)
                curveToRelative(-38.1f, 8.1f, -69.4f, -19.5f, -78.2f, -51.8f)
                lineToRelative(-0.8f, -2.8f)
                curveToRelative(-2.7f, -9.8f, 2.4f, -20.1f, 11.8f, -24f)
                lineToRelative(48.7f, -20.3f)
                curveToRelative(8.3f, -3.4f, 17.8f, -1.1f, 23.5f, 5.9f)
                lineToRelative(19.3f, 23.6f)
                curveToRelative(35.1f, -17.4f, 63.4f, -46.6f, 79.6f, -82.4f)
                lineToRelative(-22.1f, -18f)
                curveToRelative(-6.9f, -5.7f, -9.3f, -15.2f, -5.9f, -23.5f)
                lineToRelative(20.3f, -48.7f)
                curveToRelative(3.9f, -9.4f, 14.2f, -14.4f, 24f, -11.8f)
                close()
            }
        }.build()
        return _SquarePhoneFlip!!
    }

@Suppress("ObjectPropertyName")
private var _SquarePhoneFlip: ImageVector? = null
