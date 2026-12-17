package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitlabLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(220.23f, 110.84f)
                lineTo(128f, 176f)
                lineTo(35.77f, 110.84f)
                lineTo(53.5f, 43f)
                arcTo(3.93f, 3.93f, 0f, false, true, 61f, 42.62f)
                lineTo(80.65f, 96f)
                horizontalLineToRelative(94.7f)
                lineTo(195f, 42.62f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 7.53f, 0.38f)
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
                moveTo(58f, 57.5f)
                lineTo(73.13f, 98.76f)
                arcTo(8f, 8f, 0f, false, false, 80.64f, 104f)
                horizontalLineToRelative(94.72f)
                arcToRelative(8f, 8f, 0f, false, false, 7.51f, -5.24f)
                lineTo(198f, 57.5f)
                lineToRelative(13.07f, 50f)
                lineTo(128f, 166.21f)
                lineTo(44.9f, 107.5f)
                close()
                moveTo(40.68f, 124.11f)
                lineTo(114.13f, 176f)
                lineTo(93.41f, 190.65f)
                lineTo(57.09f, 165f)
                arcTo(41.06f, 41.06f, 0f, false, true, 40.68f, 124.11f)
                close()
                moveToRelative(87.32f, 91f)
                lineToRelative(-20.73f, -14.65f)
                lineTo(128f, 185.8f)
                lineToRelative(20.73f, 14.64f)
                close()
                moveTo(198.91f, 165f)
                lineToRelative(-36.32f, 25.66f)
                lineTo(141.87f, 176f)
                lineToRelative(73.45f, -51.9f)
                arcTo(41.06f, 41.06f, 0f, false, true, 198.91f, 165f)
                close()
            }
        }.build()
        return _GitlabLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogo: ImageVector? = null
