package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitlabLogo: ImageVector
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
                moveTo(58.61f, 70.86f)
                lineToRelative(10.76f, 29.28f)
                arcTo(12f, 12f, 0f, false, false, 80.64f, 108f)
                horizontalLineToRelative(94.72f)
                arcToRelative(12f, 12f, 0f, false, false, 11.27f, -7.86f)
                lineToRelative(10.76f, -29.28f)
                lineToRelative(9.14f, 35f)
                lineTo(128f, 161.31f)
                lineTo(49.47f, 105.83f)
                close()
                moveTo(44f, 131.37f)
                lineTo(107.2f, 176f)
                lineToRelative(-13.79f, 9.74f)
                lineToRelative(-34f, -24f)
                arcTo(36.86f, 36.86f, 0f, false, true, 44f, 131.37f)
                close()
                moveToRelative(84f, 78.82f)
                lineToRelative(-13.79f, -9.75f)
                lineTo(128f, 190.7f)
                lineToRelative(13.79f, 9.74f)
                close()
                moveToRelative(68.6f, -48.47f)
                lineToRelative(-34f, 24f)
                lineTo(148.8f, 176f)
                lineTo(212f, 131.37f)
                arcTo(36.86f, 36.86f, 0f, false, true, 196.6f, 161.72f)
                close()
            }
        }.build()
        return _GitlabLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogo: ImageVector? = null
