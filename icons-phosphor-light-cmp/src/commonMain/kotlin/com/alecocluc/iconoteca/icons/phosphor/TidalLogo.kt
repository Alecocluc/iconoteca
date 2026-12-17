package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TidalLogo: ImageVector
    get() {
        if (_TidalLogo != null) {
            return _TidalLogo!!
        }
        _TidalLogo = ImageVector.Builder(
            name = "TidalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.24f, 91.76f)
                lineToRelative(-40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(168f, 87.52f)
                lineTo(132.24f, 51.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(88f, 87.52f)
                lineTo(52.24f, 51.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(40f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineTo(88f, 104.48f)
                lineTo(119.52f, 136f)
                lineTo(83.76f, 171.76f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(40f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.48f)
                lineTo(136.48f, 136f)
                lineTo(168f, 104.48f)
                lineToRelative(35.76f, 35.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(40f, -40f)
                arcTo(6f, 6f, 0f, false, false, 252.24f, 91.76f)
                close()
                moveTo(48f, 127.51f)
                lineTo(16.49f, 96f)
                lineTo(48f, 64.49f)
                lineTo(79.51f, 96f)
                close()
                moveToRelative(80f, 80f)
                lineTo(96.49f, 176f)
                lineTo(128f, 144.49f)
                lineTo(159.51f, 176f)
                close()
                moveToRelative(0f, -80f)
                lineTo(96.49f, 96f)
                lineTo(128f, 64.49f)
                lineTo(159.51f, 96f)
                close()
                moveToRelative(80f, 0f)
                lineTo(176.49f, 96f)
                lineTo(208f, 64.49f)
                lineTo(239.51f, 96f)
                close()
            }
        }.build()
        return _TidalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TidalLogo: ImageVector? = null
