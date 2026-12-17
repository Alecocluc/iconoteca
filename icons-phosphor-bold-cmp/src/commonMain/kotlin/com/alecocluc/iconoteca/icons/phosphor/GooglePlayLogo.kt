package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GooglePlayLogo: ImageVector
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
                moveTo(225.79f, 110.7f)
                lineTo(58f, 14.65f)
                arcToRelative(20.24f, 20.24f, 0f, false, false, -20.12f, 0.06f)
                arcTo(19.62f, 19.62f, 0f, false, false, 28f, 31.84f)
                verticalLineTo(224.16f)
                arcToRelative(19.62f, 19.62f, 0f, false, false, 9.91f, 17.13f)
                arcToRelative(20.22f, 20.22f, 0f, false, false, 20.12f, 0.06f)
                lineToRelative(167.76f, -96f)
                arcToRelative(19.76f, 19.76f, 0f, false, false, 0f, -34.6f)
                close()
                moveTo(52f, 203f)
                verticalLineTo(53f)
                lineToRelative(75f, 75f)
                close()
                moveTo(144f, 145f)
                lineToRelative(12.4f, 12.4f)
                lineToRelative(-58f, 33.2f)
                close()
                moveTo(98.41f, 65.43f)
                lineToRelative(58f, 33.2f)
                lineTo(144f, 111f)
                close()
                moveTo(178f, 145f)
                lineToRelative(-17f, -17f)
                lineToRelative(17f, -17f)
                lineToRelative(29.72f, 17f)
                close()
            }
        }.build()
        return _GooglePlayLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlayLogo: ImageVector? = null
