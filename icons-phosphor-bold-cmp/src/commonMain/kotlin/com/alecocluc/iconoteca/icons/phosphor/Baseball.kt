package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Baseball: ImageVector
    get() {
        if (_Baseball != null) {
            return _Baseball!!
        }
        _Baseball = ImageVector.Builder(
            name = "Baseball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveTo(77f, 194.66f)
                arcTo(108.9f, 108.9f, 0f, false, false, 85.54f, 182f)
                arcToRelative(12f, 12f, 0f, true, false, -20.77f, -12f)
                arcTo(83.28f, 83.28f, 0f, false, true, 60f, 177.27f)
                arcToRelative(83.73f, 83.73f, 0f, false, true, 0f, -98.54f)
                arcTo(83.28f, 83.28f, 0f, false, true, 64.77f, 86f)
                arcTo(12f, 12f, 0f, true, false, 85.54f, 74f)
                arcTo(108.9f, 108.9f, 0f, false, false, 77f, 61.34f)
                arcToRelative(83.76f, 83.76f, 0f, false, true, 102.06f, 0f)
                arcTo(108.9f, 108.9f, 0f, false, false, 170.46f, 74f)
                arcToRelative(12f, 12f, 0f, true, false, 20.77f, 12f)
                arcTo(83.28f, 83.28f, 0f, false, true, 196f, 78.73f)
                arcToRelative(83.73f, 83.73f, 0f, false, true, 0f, 98.54f)
                arcToRelative(83.28f, 83.28f, 0f, false, true, -4.74f, -7.28f)
                arcToRelative(12f, 12f, 0f, true, false, -20.77f, 12f)
                arcTo(108.9f, 108.9f, 0f, false, false, 179f, 194.66f)
                arcToRelative(83.76f, 83.76f, 0f, false, true, -102.06f, 0f)
                close()
                moveToRelative(22.2f, -80.14f)
                arcTo(110f, 110f, 0f, false, true, 100f, 128f)
                arcToRelative(110f, 110f, 0f, false, true, -0.83f, 13.48f)
                arcTo(12f, 12f, 0f, false, true, 87.27f, 152f)
                arcToRelative(12.83f, 12.83f, 0f, false, true, -1.5f, -0.09f)
                arcToRelative(12f, 12f, 0f, false, true, -10.42f, -13.39f)
                arcTo(85.75f, 85.75f, 0f, false, false, 76f, 128f)
                arcToRelative(85.75f, 85.75f, 0f, false, false, -0.65f, -10.52f)
                arcToRelative(12f, 12f, 0f, true, true, 23.82f, -3f)
                close()
                moveToRelative(71.06f, 37.39f)
                arcToRelative(12.83f, 12.83f, 0f, false, true, -1.5f, 0.09f)
                arcToRelative(12f, 12f, 0f, false, true, -11.9f, -10.52f)
                arcToRelative(109.88f, 109.88f, 0f, false, true, 0f, -27f)
                arcToRelative(12f, 12f, 0f, true, true, 23.82f, 3f)
                arcToRelative(85.46f, 85.46f, 0f, false, false, 0f, 21f)
                arcTo(12f, 12f, 0f, false, true, 170.23f, 151.91f)
                close()
            }
        }.build()
        return _Baseball!!
    }

@Suppress("ObjectPropertyName")
private var _Baseball: ImageVector? = null
