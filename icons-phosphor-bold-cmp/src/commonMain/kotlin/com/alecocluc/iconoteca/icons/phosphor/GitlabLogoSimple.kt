package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitlabLogoSimple: ImageVector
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
                moveTo(234f, 116.09f)
                lineTo(214.13f, 40f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -30.42f, -1.48f)
                lineTo(167f, 84f)
                horizontalLineTo(89f)
                lineTo(72.29f, 38.49f)
                arcTo(15.94f, 15.94f, 0f, false, false, 41.87f, 40f)
                lineTo(22f, 116.09f)
                arcToRelative(61.19f, 61.19f, 0f, false, false, 23.57f, 65.23f)
                lineToRelative(73.27f, 51.77f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 18.36f, 0f)
                lineToRelative(73.27f, -51.77f)
                arcTo(61.19f, 61.19f, 0f, false, false, 234f, 116.09f)
                close()
                moveTo(196.6f, 161.72f)
                lineTo(128f, 210.19f)
                lineTo(59.4f, 161.72f)
                arcToRelative(37.08f, 37.08f, 0f, false, true, -14.19f, -39.56f)
                lineToRelative(13.4f, -51.3f)
                lineToRelative(10.76f, 29.28f)
                arcTo(12f, 12f, 0f, false, false, 80.64f, 108f)
                horizontalLineToRelative(94.72f)
                arcToRelative(12f, 12f, 0f, false, false, 11.27f, -7.86f)
                lineToRelative(10.76f, -29.28f)
                lineToRelative(13.4f, 51.3f)
                arcTo(37.08f, 37.08f, 0f, false, true, 196.6f, 161.72f)
                close()
            }
        }.build()
        return _GitlabLogoSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogoSimple: ImageVector? = null
