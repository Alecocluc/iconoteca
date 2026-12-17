package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Inbox: ImageVector
    get() {
        if (_Inbox != null) {
            return _Inbox!!
        }
        _Inbox = ImageVector.Builder(
            name = "Inbox",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(91.8f, 32f)
                curveTo(59.9f, 32f, 32.9f, 55.4f, 28.4f, 86.9f)
                lineTo(0.6f, 281.2f)
                curveToRelative(-0.4f, 3f, -0.6f, 6f, -0.6f, 9.1f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -125.7f)
                curveToRelative(0f, -3f, -0.2f, -6.1f, -0.6f, -9.1f)
                lineTo(483.6f, 86.9f)
                curveTo(479.1f, 55.4f, 452.1f, 32f, 420.2f, 32f)
                lineTo(91.8f, 32f)
                close()
                moveToRelative(0f, 64f)
                lineToRelative(328.5f, 0f)
                lineToRelative(27.4f, 192f)
                lineToRelative(-59.9f, 0f)
                curveToRelative(-12.1f, 0f, -23.2f, 6.8f, -28.6f, 17.7f)
                lineToRelative(-14.3f, 28.6f)
                curveToRelative(-5.4f, 10.8f, -16.5f, 17.7f, -28.6f, 17.7f)
                lineToRelative(-120.4f, 0f)
                curveToRelative(-12.1f, 0f, -23.2f, -6.8f, -28.6f, -17.7f)
                lineToRelative(-14.3f, -28.6f)
                curveToRelative(-5.4f, -10.8f, -16.5f, -17.7f, -28.6f, -17.7f)
                lineTo(64.3f, 288f)
                lineTo(91.8f, 96f)
                close()
            }
        }.build()
        return _Inbox!!
    }

@Suppress("ObjectPropertyName")
private var _Inbox: ImageVector? = null
