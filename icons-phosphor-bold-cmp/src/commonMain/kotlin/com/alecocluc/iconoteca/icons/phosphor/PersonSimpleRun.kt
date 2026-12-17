package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonSimpleRun: ImageVector
    get() {
        if (_PersonSimpleRun != null) {
            return _PersonSimpleRun!!
        }
        _PersonSimpleRun = ImageVector.Builder(
            name = "PersonSimpleRun",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 92f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 152f, 92f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 152f, 44f)
                close()
                moveToRelative(76f, 93.4f)
                arcToRelative(12f, 12f, 0f, false, true, -7f, 10.91f)
                arcToRelative(66f, 66f, 0f, false, true, -21.47f, 3.78f)
                curveToRelative(-14f, 0f, -34.25f, -3.82f, -59.77f, -19f)
                arcToRelative(177f, 177f, 0f, false, true, -10.27f, 21f)
                curveTo(153.12f, 162.83f, 188f, 183.8f, 188f, 232f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                curveToRelative(0f, -18.69f, -6.95f, -33.06f, -21.26f, -43.94f)
                curveToRelative(-9.16f, -7f, -19.55f, -11f, -27.43f, -13.34f)
                curveToRelative(-0.81f, 1f, -1.64f, 2f, -2.5f, 2.95f)
                curveToRelative(-20f, 22.87f, -44.82f, 34.76f, -72.25f, 34.76f)
                arcToRelative(97.33f, 97.33f, 0f, false, true, -9.75f, -0.49f)
                arcToRelative(12f, 12f, 0f, true, true, 2.39f, -23.88f)
                curveToRelative(52.3f, 5.22f, 77.48f, -45.92f, 85.79f, -67.75f)
                curveTo(84.8f, 102.46f, 63.74f, 118.78f, 63.51f, 119f)
                arcToRelative(12f, 12f, 0f, false, true, -15f, -18.72f)
                curveTo(50.08f, 99f, 88f, 69.44f, 142.75f, 106.62f)
                curveToRelative(43.1f, 29.31f, 68.1f, 19.92f, 68.5f, 19.76f)
                arcToRelative(12f, 12f, 0f, false, true, 16.75f, 11f)
                close()
            }
        }.build()
        return _PersonSimpleRun!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleRun: ImageVector? = null
