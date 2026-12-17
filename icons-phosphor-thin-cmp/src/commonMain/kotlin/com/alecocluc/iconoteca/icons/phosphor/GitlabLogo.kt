package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitlabLogo: ImageVector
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
                moveTo(226.27f, 118.11f)
                lineTo(206.38f, 42f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, -15.16f, -0.75f)
                lineTo(172.57f, 92f)
                horizontalLineTo(83.43f)
                lineTo(64.78f, 41.24f)
                arcTo(7.94f, 7.94f, 0f, false, false, 49.62f, 42f)
                lineTo(29.73f, 118.11f)
                arcToRelative(53.16f, 53.16f, 0f, false, false, 20.44f, 56.68f)
                lineToRelative(73.27f, 51.76f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, 9.12f, 0f)
                lineToRelative(73.27f, -51.76f)
                arcTo(53.16f, 53.16f, 0f, false, false, 226.27f, 118.11f)
                close()
                moveToRelative(-169f, -74f)
                lineTo(76.89f, 97.38f)
                arcTo(4f, 4f, 0f, false, false, 80.64f, 100f)
                horizontalLineToRelative(94.72f)
                arcToRelative(4f, 4f, 0f, false, false, 3.75f, -2.62f)
                lineToRelative(19.57f, -53.22f)
                lineToRelative(17f, 65f)
                lineTo(128f, 171.11f)
                lineTo(40.33f, 109.17f)
                close()
                moveToRelative(-19.84f, 76f)
                lineToRelative(0.7f, -2.7f)
                lineTo(121.07f, 176f)
                lineTo(93.41f, 195.54f)
                lineTo(54.78f, 168.25f)
                arcTo(45.11f, 45.11f, 0f, false, true, 37.47f, 120.14f)
                close()
                moveTo(128f, 220f)
                lineToRelative(-27.66f, -19.54f)
                lineTo(128f, 180.9f)
                lineToRelative(27.66f, 19.54f)
                close()
                moveToRelative(73.22f, -51.73f)
                lineToRelative(-38.63f, 27.29f)
                lineTo(134.93f, 176f)
                lineToRelative(82.9f, -58.56f)
                lineToRelative(0.7f, 2.7f)
                arcTo(45.11f, 45.11f, 0f, false, true, 201.22f, 168.25f)
                close()
            }
        }.build()
        return _GitlabLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogo: ImageVector? = null
