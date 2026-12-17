package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitlabLogo: ImageVector
    get() {
        if (_GitlabLogo != null) {
            return _GitlabLogo!!
        }
        _GitlabLogo = ImageVector.Builder(
            name = "GitlabLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.21f, 117.61f)
                lineTo(208.32f, 41.49f)
                arcToRelative(9.94f, 9.94f, 0f, false, false, -19f, -0.93f)
                lineTo(171.17f, 90f)
                horizontalLineTo(84.83f)
                lineTo(66.66f, 40.56f)
                arcToRelative(9.94f, 9.94f, 0f, false, false, -19f, 0.93f)
                lineTo(27.79f, 117.61f)
                arcTo(55.18f, 55.18f, 0f, false, false, 49f, 176.42f)
                lineToRelative(73.27f, 51.77f)
                arcToRelative(9.94f, 9.94f, 0f, false, false, 11.44f, 0f)
                lineTo(207f, 176.42f)
                arcTo(55.18f, 55.18f, 0f, false, false, 228.21f, 117.61f)
                close()
                moveTo(57.65f, 50.82f)
                lineTo(75f, 98.07f)
                arcTo(6f, 6f, 0f, false, false, 80.64f, 102f)
                horizontalLineToRelative(94.72f)
                arcTo(6f, 6f, 0f, false, false, 181f, 98.07f)
                lineToRelative(17.36f, -47.25f)
                lineToRelative(15f, 57.52f)
                lineTo(128f, 168.66f)
                lineTo(42.62f, 108.34f)
                close()
                moveTo(39.38f, 120.74f)
                lineTo(117.6f, 176f)
                lineTo(93.41f, 193.1f)
                lineTo(55.94f, 166.62f)
                arcTo(43.1f, 43.1f, 0f, false, true, 39.38f, 120.74f)
                close()
                moveTo(128f, 217.53f)
                lineToRelative(-24.19f, -17.09f)
                lineTo(128f, 183.35f)
                lineToRelative(24.19f, 17.09f)
                close()
                moveToRelative(72.06f, -50.91f)
                lineTo(162.59f, 193.1f)
                lineTo(138.4f, 176f)
                lineToRelative(78.22f, -55.26f)
                arcTo(43.1f, 43.1f, 0f, false, true, 200.06f, 166.62f)
                close()
            }
        }.build()
        return _GitlabLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogo: ImageVector? = null
