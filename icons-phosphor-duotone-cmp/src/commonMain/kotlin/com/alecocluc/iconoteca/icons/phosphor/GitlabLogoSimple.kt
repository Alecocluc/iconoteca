package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitlabLogoSimple: ImageVector
    get() {
        if (_GitlabLogoSimple != null) {
            return _GitlabLogoSimple!!
        }
        _GitlabLogoSimple = ImageVector.Builder(
            name = "GitlabLogoSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(203.52f, 171.52f)
                lineToRelative(-73.26f, 51.76f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -4.52f, 0f)
                lineTo(52.48f, 171.52f)
                arcToRelative(49f, 49f, 0f, false, true, -18.87f, -52.4f)
                lineTo(53.5f, 43f)
                arcTo(3.93f, 3.93f, 0f, false, true, 61f, 42.62f)
                lineTo(80.65f, 96f)
                horizontalLineToRelative(94.7f)
                lineTo(195f, 42.62f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 7.53f, 0.38f)
                lineToRelative(19.89f, 76.12f)
                arcTo(49f, 49f, 0f, false, true, 203.52f, 171.52f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.15f, 117.1f)
                lineTo(210.25f, 41f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, -22.79f, -1.11f)
                lineTo(169.78f, 88f)
                horizontalLineTo(86.22f)
                lineTo(68.54f, 39.87f)
                arcTo(11.94f, 11.94f, 0f, false, false, 45.75f, 41f)
                lineTo(25.85f, 117.1f)
                arcToRelative(57.19f, 57.19f, 0f, false, false, 22f, 61f)
                lineToRelative(73.27f, 51.76f)
                arcToRelative(11.91f, 11.91f, 0f, false, false, 13.74f, 0f)
                lineToRelative(73.27f, -51.76f)
                arcTo(57.19f, 57.19f, 0f, false, false, 230.15f, 117.1f)
                close()
                moveTo(198.91f, 165f)
                lineTo(128f, 215.09f)
                lineTo(57.09f, 165f)
                arcToRelative(41.1f, 41.1f, 0f, false, true, -15.75f, -43.84f)
                lineTo(58f, 57.5f)
                lineTo(73.13f, 98.76f)
                arcTo(8f, 8f, 0f, false, false, 80.64f, 104f)
                horizontalLineToRelative(94.72f)
                arcToRelative(8f, 8f, 0f, false, false, 7.51f, -5.24f)
                lineTo(198f, 57.5f)
                lineToRelative(16.63f, 63.65f)
                arcTo(41.1f, 41.1f, 0f, false, true, 198.91f, 165f)
                close()
            }
        }.build()
        return _GitlabLogoSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogoSimple: ImageVector? = null
