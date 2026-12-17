package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GooglePlayLogo: ImageVector
    get() {
        if (_GooglePlayLogo != null) {
            return _GooglePlayLogo!!
        }
        _GooglePlayLogo = ImageVector.Builder(
            name = "GooglePlayLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.84f, 115.93f)
                lineTo(55f, 19.89f)
                arcToRelative(14f, 14f, 0f, false, false, -14.12f, 0f)
                arcTo(13.68f, 13.68f, 0f, false, false, 34f, 31.87f)
                verticalLineTo(224.13f)
                arcToRelative(13.68f, 13.68f, 0f, false, false, 6.92f, 11.94f)
                arcToRelative(14f, 14f, 0f, false, false, 14.12f, 0f)
                lineToRelative(167.8f, -96f)
                arcToRelative(13.75f, 13.75f, 0f, false, false, 0f, -24.14f)
                close()
                moveTo(46f, 217.5f)
                verticalLineTo(38.5f)
                lineTo(135.51f, 128f)
                close()
                moveToRelative(98f, -81f)
                lineToRelative(22.19f, 22.19f)
                lineTo(62.4f, 218.07f)
                close()
                moveTo(62.4f, 37.93f)
                lineToRelative(103.79f, 59.4f)
                lineTo(144f, 119.52f)
                close()
                moveTo(217f, 129.58f)
                lineToRelative(-0.1f, 0.06f)
                lineTo(177f, 152.49f)
                lineTo(152.49f, 128f)
                lineTo(177f, 103.51f)
                lineToRelative(39.94f, 22.85f)
                lineToRelative(0.1f, 0.06f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, 0f, 3.16f)
                close()
            }
        }.build()
        return _GooglePlayLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlayLogo: ImageVector? = null
