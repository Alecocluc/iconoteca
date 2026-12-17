package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Dog: ImageVector
    get() {
        if (_Dog != null) {
            return _Dog!!
        }
        _Dog = ImageVector.Builder(
            name = "Dog",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 140f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 102f, 140f)
                close()
                moveToRelative(62f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 130f)
                close()
                moveToRelative(65.77f, 10.72f)
                arcToRelative(14.24f, 14.24f, 0f, false, true, -5.89f, 1.29f)
                arcToRelative(13.72f, 13.72f, 0f, false, true, -9.88f, -4.23f)
                verticalLineTo(184f)
                arcToRelative(38f, 38f, 0f, false, true, -38f, 38f)
                horizontalLineTo(80f)
                arcToRelative(38f, 38f, 0f, false, true, -38f, -38f)
                verticalLineTo(137.78f)
                arcTo(13.76f, 13.76f, 0f, false, true, 32.11f, 142f)
                arcToRelative(14.23f, 14.23f, 0f, false, true, -5.88f, -1.29f)
                arcToRelative(13.82f, 13.82f, 0f, false, true, -8f, -15.34f)
                lineToRelative(16.42f, -88f)
                arcToRelative(14f, 14f, 0f, false, true, 17.16f, -11f)
                lineToRelative(0.24f, 0.07f)
                lineTo(104.86f, 42f)
                horizontalLineToRelative(46.28f)
                lineToRelative(52.79f, -15.51f)
                lineToRelative(0.24f, -0.07f)
                arcToRelative(14f, 14f, 0f, false, true, 17.16f, 11f)
                lineToRelative(16.42f, 88f)
                arcTo(13.81f, 13.81f, 0f, false, true, 229.77f, 140.72f)
                close()
                moveTo(93.88f, 51.27f)
                lineTo(48.84f, 38f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.49f, 0.27f)
                arcToRelative(2f, 2f, 0f, false, false, -0.88f, 1.32f)
                lineToRelative(-16.42f, 88f)
                arcToRelative(2f, 2f, 0f, false, false, 3.54f, 1.61f)
                close()
                moveTo(202f, 184f)
                verticalLineTo(122.43f)
                lineTo(149.06f, 54f)
                horizontalLineTo(106.94f)
                lineTo(54f, 122.43f)
                verticalLineTo(184f)
                arcToRelative(26f, 26f, 0f, false, false, 26f, 26f)
                horizontalLineToRelative(42f)
                verticalLineTo(194.48f)
                lineToRelative(-14.24f, -14.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 183.51f)
                lineToRelative(11.76f, -11.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(134f, 194.48f)
                verticalLineTo(210f)
                horizontalLineToRelative(42f)
                arcTo(26f, 26f, 0f, false, false, 202f, 184f)
                close()
                moveTo(226f, 127.6f)
                lineToRelative(-16.42f, -88f)
                arcToRelative(2f, 2f, 0f, false, false, -0.88f, -1.31f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -1.49f, -0.27f)
                lineToRelative(-45f, 13.23f)
                lineToRelative(60.32f, 78f)
                arcTo(2f, 2f, 0f, false, false, 226f, 127.6f)
                close()
            }
        }.build()
        return _Dog!!
    }

@Suppress("ObjectPropertyName")
private var _Dog: ImageVector? = null
