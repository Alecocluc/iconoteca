package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.59f, 116.35f)
                lineTo(151.41f, 60.18f)
                arcToRelative(14f, 14f, 0f, false, false, -14.22f, -0.46f)
                arcTo(13.83f, 13.83f, 0f, false, false, 130f, 71.84f)
                verticalLineToRelative(41f)
                lineTo(47.41f, 60.18f)
                arcToRelative(14f, 14f, 0f, false, false, -14.22f, -0.46f)
                arcTo(13.83f, 13.83f, 0f, false, false, 26f, 71.84f)
                verticalLineTo(184.16f)
                arcToRelative(13.83f, 13.83f, 0f, false, false, 7.19f, 12.12f)
                arcToRelative(14f, 14f, 0f, false, false, 14.22f, -0.46f)
                lineTo(130f, 143.21f)
                verticalLineToRelative(40.95f)
                arcToRelative(13.83f, 13.83f, 0f, false, false, 7.19f, 12.12f)
                arcToRelative(14f, 14f, 0f, false, false, 14.22f, -0.46f)
                lineToRelative(88.18f, -56.17f)
                arcToRelative(13.79f, 13.79f, 0f, false, false, 0f, -23.3f)
                close()
                moveTo(129.15f, 129.53f)
                lineTo(41f, 185.69f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -2f, 0.06f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1f, -1.59f)
                verticalLineTo(71.84f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1f, -1.59f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -0.26f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 1f, 0.32f)
                lineToRelative(88.19f, 56.16f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0f, 3.06f)
                close()
                moveToRelative(104f, 0f)
                lineTo(145f, 185.69f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -2f, 0.06f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1f, -1.59f)
                verticalLineTo(71.84f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1f, -1.59f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -0.26f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 1f, 0.32f)
                lineToRelative(88.19f, 56.16f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0f, 3.06f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
