package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.36f, 116.19f)
                lineTo(87.28f, 28.06f)
                arcToRelative(14f, 14f, 0f, false, false, -14.18f, -0.27f)
                arcTo(13.69f, 13.69f, 0f, false, false, 66f, 39.87f)
                verticalLineTo(216.13f)
                arcToRelative(13.69f, 13.69f, 0f, false, false, 7.1f, 12.08f)
                arcToRelative(14f, 14f, 0f, false, false, 14.18f, -0.27f)
                lineToRelative(144.08f, -88.13f)
                arcToRelative(13.82f, 13.82f, 0f, false, false, 0f, -23.62f)
                close()
                moveToRelative(-6.26f, 13.38f)
                lineTo(81f, 217.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.06f, 0f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, -1f, -1.61f)
                verticalLineTo(39.87f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, 1f, -1.61f)
                arcTo(2.06f, 2.06f, 0f, false, true, 80f, 38f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 0.31f)
                lineTo(225.1f, 126.43f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 0f, 3.14f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
