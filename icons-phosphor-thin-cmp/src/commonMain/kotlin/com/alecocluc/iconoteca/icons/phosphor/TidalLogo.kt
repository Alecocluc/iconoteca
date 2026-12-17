package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TidalLogo: ImageVector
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
                moveTo(250.83f, 93.17f)
                lineToRelative(-40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineTo(168f, 90.34f)
                lineTo(130.83f, 53.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineTo(88f, 90.34f)
                lineTo(50.83f, 53.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(40f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineTo(88f, 101.66f)
                lineTo(122.34f, 136f)
                lineTo(85.17f, 173.17f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(40f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineTo(133.66f, 136f)
                lineTo(168f, 101.66f)
                lineToRelative(37.17f, 37.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(40f, -40f)
                arcTo(4f, 4f, 0f, false, false, 250.83f, 93.17f)
                close()
                moveTo(48f, 130.34f)
                lineTo(13.66f, 96f)
                lineTo(48f, 61.66f)
                lineTo(82.34f, 96f)
                close()
                moveToRelative(80f, 80f)
                lineTo(93.66f, 176f)
                lineTo(128f, 141.66f)
                lineTo(162.34f, 176f)
                close()
                moveToRelative(0f, -80f)
                lineTo(93.66f, 96f)
                lineTo(128f, 61.66f)
                lineTo(162.34f, 96f)
                close()
                moveToRelative(80f, 0f)
                lineTo(173.66f, 96f)
                lineTo(208f, 61.66f)
                lineTo(242.34f, 96f)
                close()
            }
        }.build()
        return _TidalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TidalLogo: ImageVector? = null
