package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Xmpp: ImageVector
    get() {
        if (_Xmpp != null) {
            return _Xmpp!!
        }
        _Xmpp = ImageVector.Builder(
            name = "Xmpp",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 47.2f)
                curveToRelative(3.5f, 137.1f, 117.1f, 278.6f, 252.9f, 356.7f)
                curveToRelative(-31.5f, 25f, -67.2f, 44.1f, -106.2f, 53.9f)
                lineToRelative(0f, 5.4f)
                curveToRelative(56.4f, -2.3f, 98.1f, -20.1f, 141.3f, -40.7f)
                curveToRelative(65.7f, 34.6f, 122.2f, 39.9f, 141.4f, 40.7f)
                lineToRelative(0f, -5.4f)
                curveToRelative(-39f, -9.8f, -74.7f, -28.8f, -106.2f, -53.8f)
                curveToRelative(135.7f, -78.2f, 249.3f, -219.8f, 252.8f, -356.8f)
                curveToRelative(-58.4f, 25.7f, -119.1f, 44.2f, -180.1f, 62.3f)
                lineToRelative(0f, 0f)
                curveToRelative(3.4f, 59f, -20.2f, 170.4f, -107.9f, 262.3f)
                curveToRelative(-88.4f, -92.3f, -111.2f, -204.1f, -107.8f, -262.3f)
                lineToRelative(0f, 0f)
                curveTo(117.7f, 92.6f, 59.3f, 70.2f, 0f, 47.2f)
                close()
                moveTo(93.9f, 97f)
                lineToRelative(73.6f, 21.8f)
                curveTo(165.4f, 216f, 226.8f, 358f, 341.3f, 432.2f)
                curveTo(190.5f, 376.9f, 89.9f, 215.7f, 93.9f, 97f)
                close()
                moveToRelative(388.3f, 0f)
                curveToRelative(3.3f, 99f, -65.6f, 224.7f, -171.7f, 296.4f)
                curveToRelative(-4.7f, -4.1f, -9.3f, -8.4f, -13.8f, -12.7f)
                curveToRelative(77f, -80.2f, 113.2f, -186.3f, 111.9f, -261.9f)
                lineTo(482.1f, 97f)
                close()
                moveTo(264.5f, 410.5f)
                curveToRelative(3f, 1.6f, 5.9f, 3.2f, 8.9f, 4.7f)
                curveToRelative(-12.5f, 6.4f, -25.4f, 12.1f, -38.6f, 17f)
                curveToRelative(10.3f, -6.7f, 20.2f, -13.9f, 29.7f, -21.7f)
                close()
            }
        }.build()
        return _Xmpp!!
    }

@Suppress("ObjectPropertyName")
private var _Xmpp: ImageVector? = null
