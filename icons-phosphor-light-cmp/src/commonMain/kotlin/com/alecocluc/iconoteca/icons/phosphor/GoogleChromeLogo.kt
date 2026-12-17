package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GoogleChromeLogo: ImageVector
    get() {
        if (_GoogleChromeLogo != null) {
            return _GoogleChromeLogo!!
        }
        _GoogleChromeLogo = ImageVector.Builder(
            name = "GoogleChromeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(90f, 90f, 0f, false, true, 77.33f, 44f)
                horizontalLineTo(128f)
                arcToRelative(46.07f, 46.07f, 0f, false, false, -44.93f, 36.17f)
                lineTo(56.91f, 72.87f)
                arcTo(89.91f, 89.91f, 0f, false, true, 128f, 38f)
                close()
                moveToRelative(34f, 90f)
                arcToRelative(34f, 34f, 0f, true, true, -34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 162f, 128f)
                close()
                moveTo(38f, 128f)
                arcTo(89.4f, 89.4f, 0f, false, true, 49.5f, 84f)
                lineToRelative(38.66f, 67f)
                curveToRelative(0.06f, 0.1f, 0.13f, 0.18f, 0.19f, 0.27f)
                arcTo(45.94f, 45.94f, 0f, false, false, 142f, 171.83f)
                lineToRelative(-26.17f, 45.34f)
                arcTo(90.13f, 90.13f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(91.16f, 90f)
                lineToRelative(38.68f, -67f)
                lineToRelative(0.21f, -0.41f)
                arcTo(45.9f, 45.9f, 0f, false, false, 159f, 94f)
                horizontalLineToRelative(52.37f)
                arcToRelative(90f, 90f, 0f, false, true, -82.16f, 124f)
                close()
            }
        }.build()
        return _GoogleChromeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleChromeLogo: ImageVector? = null
