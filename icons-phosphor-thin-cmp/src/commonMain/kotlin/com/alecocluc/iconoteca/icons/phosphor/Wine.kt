package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Wine: ImageVector
    get() {
        if (_Wine != null) {
            return _Wine!!
        }
        _Wine = ImageVector.Builder(
            name = "Wine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.5f, 96.8f)
                lineTo(179.72f, 22.87f)
                arcTo(4f, 4f, 0f, false, false, 175.89f, 20f)
                horizontalLineTo(80.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.83f, 2.87f)
                lineTo(54.5f, 96.8f)
                arcToRelative(59.51f, 59.51f, 0f, false, false, 16.32f, 60.62f)
                arcTo(83.39f, 83.39f, 0f, false, false, 124f, 179.91f)
                verticalLineTo(228f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(179.91f)
                arcToRelative(83.39f, 83.39f, 0f, false, false, 53.18f, -22.49f)
                arcTo(59.51f, 59.51f, 0f, false, false, 201.5f, 96.8f)
                close()
                moveTo(83.1f, 28f)
                horizontalLineToRelative(89.8f)
                lineToRelative(20.93f, 71.06f)
                curveToRelative(0.43f, 1.49f, 0.8f, 3f, 1.1f, 4.47f)
                curveToRelative(-23.64f, 10.47f, -50.76f, 0.18f, -65.12f, -7.1f)
                curveToRelative(-28.22f, -14.29f, -49.48f, -14.1f, -63.88f, -10.14f)
                close()
                moveToRelative(96.62f, 123.57f)
                arcToRelative(75.68f, 75.68f, 0f, false, true, -103.44f, 0f)
                arcTo(51.53f, 51.53f, 0f, false, true, 62.17f, 99.06f)
                lineToRelative(1f, -3.46f)
                curveToRelative(12.66f, -4.87f, 33.45f, -7f, 63f, 8f)
                curveTo(137f, 109f, 154.33f, 116f, 172.8f, 116f)
                arcTo(62.78f, 62.78f, 0f, false, false, 196f, 111.78f)
                arcTo(51.26f, 51.26f, 0f, false, true, 179.72f, 151.57f)
                close()
            }
        }.build()
        return _Wine!!
    }

@Suppress("ObjectPropertyName")
private var _Wine: ImageVector? = null
