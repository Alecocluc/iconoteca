package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitlabLogoSimple: ImageVector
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
                moveToRelative(-28.15f, 49f)
                lineTo(128f, 217.53f)
                lineTo(55.94f, 166.62f)
                arcToRelative(43.12f, 43.12f, 0f, false, true, -16.54f, -46f)
                lineTo(57.65f, 50.82f)
                lineTo(75f, 98.07f)
                arcTo(6f, 6f, 0f, false, false, 80.64f, 102f)
                horizontalLineToRelative(94.72f)
                arcTo(6f, 6f, 0f, false, false, 181f, 98.07f)
                lineToRelative(17.36f, -47.25f)
                lineToRelative(18.25f, 69.82f)
                arcTo(43.12f, 43.12f, 0f, false, true, 200.06f, 166.62f)
                close()
            }
        }.build()
        return _GitlabLogoSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogoSimple: ImageVector? = null
