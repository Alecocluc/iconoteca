package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GooglePlayLogo: ImageVector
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
                moveTo(221.89f, 117.69f)
                lineTo(54.05f, 21.62f)
                arcToRelative(12f, 12f, 0f, false, false, -12.13f, 0f)
                arcTo(11.69f, 11.69f, 0f, false, false, 36f, 31.87f)
                verticalLineTo(224.13f)
                arcToRelative(11.69f, 11.69f, 0f, false, false, 5.92f, 10.21f)
                arcToRelative(12f, 12f, 0f, false, false, 12.13f, 0f)
                lineToRelative(167.77f, -96f)
                arcToRelative(11.76f, 11.76f, 0f, false, false, 0.07f, -20.66f)
                close()
                moveToRelative(-52.44f, -20.8f)
                lineTo(144f, 122.34f)
                lineTo(50.4f, 28.75f)
                close()
                moveTo(44f, 222.33f)
                verticalLineTo(33.67f)
                lineTo(138.34f, 128f)
                close()
                moveToRelative(6.4f, 4.92f)
                lineTo(144f, 133.66f)
                lineToRelative(25.45f, 25.45f)
                close()
                moveToRelative(167.51f, -95.88f)
                lineTo(176.65f, 155f)
                lineToRelative(-27f, -27f)
                lineToRelative(27f, -27f)
                lineTo(218f, 124.66f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -0.07f, 6.71f)
                close()
            }
        }.build()
        return _GooglePlayLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlayLogo: ImageVector? = null
