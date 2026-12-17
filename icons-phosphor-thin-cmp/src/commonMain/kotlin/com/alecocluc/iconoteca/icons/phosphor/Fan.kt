package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Fan: ImageVector
    get() {
        if (_Fan != null) {
            return _Fan!!
        }
        _Fan = ImageVector.Builder(
            name = "Fan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.12f, 136f)
                arcToRelative(56f, 56f, 0f, false, false, -86f, -31.56f)
                arcToRelative(28.25f, 28.25f, 0f, false, false, -4.56f, -2.39f)
                lineToRelative(17.27f, -68.94f)
                arcToRelative(4f, 4f, 0f, false, false, -1.72f, -4.34f)
                arcTo(56f, 56f, 0f, true, false, 100f, 126.62f)
                curveToRelative(0f, 0.46f, 0f, 0.92f, 0f, 1.38f)
                arcToRelative(27.39f, 27.39f, 0f, false, false, 0.26f, 3.76f)
                lineTo(31.91f, 151.28f)
                arcTo(4f, 4f, 0f, false, false, 29f, 154.94f)
                arcToRelative(56f, 56f, 0f, false, false, 41.45f, 56.62f)
                arcToRelative(56.46f, 56.46f, 0f, false, false, 14.59f, 1.93f)
                arcToRelative(56.07f, 56.07f, 0f, false, false, 55.73f, -60.59f)
                arcToRelative(27.93f, 27.93f, 0f, false, false, 4.33f, -2.77f)
                lineToRelative(51.09f, 49.44f)
                arcTo(4f, 4f, 0f, false, false, 199f, 200.7f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 1.84f, -0.45f)
                arcTo(56f, 56f, 0f, false, false, 229.12f, 136f)
                close()
                moveTo(128f, 148f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
                moveTo(76f, 76f)
                arcToRelative(48f, 48f, 0f, false, true, 71.4f, -41.92f)
                lineToRelative(-16.55f, 66.06f)
                curveToRelative(-0.94f, -0.09f, -1.89f, -0.14f, -2.85f, -0.14f)
                arcToRelative(28.06f, 28.06f, 0f, false, false, -26.34f, 18.49f)
                arcTo(47.82f, 47.82f, 0f, false, true, 76f, 76f)
                close()
                moveToRelative(33f, 123f)
                arcToRelative(48f, 48f, 0f, false, true, -72f, -40.87f)
                lineToRelative(65.5f, -18.7f)
                arcTo(28f, 28f, 0f, false, false, 128f, 156f)
                arcToRelative(28.81f, 28.81f, 0f, false, false, 4.94f, -0.44f)
                arcTo(47.81f, 47.81f, 0f, false, true, 109f, 199f)
                close()
                moveTo(216.6f, 174.54f)
                arcToRelative(47.93f, 47.93f, 0f, false, true, -17f, 17.22f)
                lineToRelative(-49f, -47.37f)
                arcToRelative(27.91f, 27.91f, 0f, false, false, -1.3f, -34.44f)
                arcToRelative(48f, 48f, 0f, false, true, 67.22f, 64.59f)
                close()
            }
        }.build()
        return _Fan!!
    }

@Suppress("ObjectPropertyName")
private var _Fan: ImageVector? = null
