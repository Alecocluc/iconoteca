package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudSun: ImageVector
    get() {
        if (_CloudSun != null) {
            return _CloudSun!!
        }
        _CloudSun = ImageVector.Builder(
            name = "CloudSun",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 68f)
                arcToRelative(80.39f, 80.39f, 0f, false, false, -18.46f, 2.15f)
                arcToRelative(59.87f, 59.87f, 0f, false, false, -6f, -7.42f)
                lineToRelative(7.57f, -10.82f)
                arcToRelative(12f, 12f, 0f, false, false, -19.66f, -13.77f)
                lineTo(111.87f, 49f)
                arcTo(59.85f, 59.85f, 0f, false, false, 89.61f, 44f)
                lineToRelative(-2.3f, -13f)
                arcToRelative(12f, 12f, 0f, false, false, -23.63f, 4.17f)
                lineToRelative(2.3f, 13f)
                arcTo(60f, 60f, 0f, false, false, 46.77f, 60.47f)
                lineTo(35.91f, 52.86f)
                arcTo(12f, 12f, 0f, false, false, 22.14f, 72.52f)
                lineTo(33f, 80.11f)
                arcTo(59.45f, 59.45f, 0f, false, false, 28f, 102.36f)
                lineToRelative(-13f, 2.3f)
                arcToRelative(12f, 12f, 0f, false, false, 2.07f, 23.82f)
                arcToRelative(12.59f, 12.59f, 0f, false, false, 2.1f, -0.18f)
                lineToRelative(13f, -2.3f)
                arcToRelative(59.29f, 59.29f, 0f, false, false, 3.44f, 7.25f)
                arcTo(56f, 56f, 0f, false, false, 76f, 228f)
                horizontalLineToRelative(80f)
                arcToRelative(80f, 80f, 0f, false, false, 0f, -160f)
                close()
                moveTo(88f, 68f)
                arcToRelative(36f, 36f, 0f, false, true, 26.45f, 11.61f)
                arcToRelative(80.37f, 80.37f, 0f, false, false, -32.06f, 36.75f)
                arcTo(56.5f, 56.5f, 0f, false, false, 76f, 116f)
                arcToRelative(55.84f, 55.84f, 0f, false, false, -20.33f, 3.83f)
                arcTo(36f, 36f, 0f, false, true, 88f, 68f)
                close()
                moveToRelative(68f, 136f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(0.28f)
                curveToRelative(-0.11f, 1.1f, -0.2f, 2.2f, -0.26f, 3.3f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 1.4f)
                arcToRelative(55.78f, 55.78f, 0f, false, true, 1.74f, -11f)
                lineToRelative(0.15f, -0.55f)
                arcTo(56.06f, 56.06f, 0f, true, true, 156f, 204f)
                close()
            }
        }.build()
        return _CloudSun!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSun: ImageVector? = null
