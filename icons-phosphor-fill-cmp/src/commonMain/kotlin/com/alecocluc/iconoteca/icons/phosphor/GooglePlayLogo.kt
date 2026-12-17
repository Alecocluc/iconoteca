package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GooglePlayLogo: ImageVector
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
                moveTo(223.82f, 114.18f)
                lineTo(56f, 18.16f)
                arcToRelative(16f, 16f, 0f, false, false, -16.12f, 0f)
                arcTo(15.68f, 15.68f, 0f, false, false, 32f, 31.87f)
                verticalLineTo(224.13f)
                arcToRelative(15.68f, 15.68f, 0f, false, false, 7.92f, 13.67f)
                arcToRelative(16f, 16f, 0f, false, false, 16.12f, 0f)
                lineToRelative(167.78f, -96f)
                arcToRelative(15.76f, 15.76f, 0f, false, false, 0f, -27.64f)
                close()
                moveTo(144f, 139.31f)
                lineToRelative(18.92f, 18.92f)
                lineToRelative(-88.5f, 50.66f)
                close()
                moveTo(74.4f, 47.1f)
                lineToRelative(88.53f, 50.67f)
                lineTo(144f, 116.69f)
                close()
                moveTo(177.31f, 150f)
                lineToRelative(-22f, -22f)
                lineToRelative(22f, -22f)
                lineToRelative(38.43f, 22f)
                close()
            }
        }.build()
        return _GooglePlayLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlayLogo: ImageVector? = null
