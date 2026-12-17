package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonSimpleRun: ImageVector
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
                moveTo(152f, 86f)
                arcToRelative(30f, 30f, 0f, true, false, -30f, -30f)
                arcTo(30f, 30f, 0f, false, false, 152f, 86f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 152f, 38f)
                close()
                moveToRelative(66.49f, 100.86f)
                curveToRelative(-0.59f, 0.27f, -7.17f, 3.13f, -18.88f, 3.13f)
                curveToRelative(-13.86f, 0f, -34.9f, -4f, -61.73f, -21f)
                arcToRelative(165.89f, 165.89f, 0f, false, true, -17.43f, 36.51f)
                curveToRelative(9.43f, 2.78f, 22f, 7.72f, 33.19f, 16.26f)
                curveTo(172.46f, 188.05f, 182f, 207.65f, 182f, 232f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                curveToRelative(0f, -44f, -37.23f, -59.18f, -56.91f, -64.11f)
                quadToRelative(-1.2f, 1.55f, -2.46f, 3.09f)
                curveToRelative(-19.25f, 23.31f, -43.34f, 35.45f, -70.11f, 35.45f)
                arcTo(90.72f, 90.72f, 0f, false, true, 31.4f, 206f)
                arcTo(6f, 6f, 0f, false, true, 32.6f, 194f)
                curveToRelative(26.63f, 2.66f, 49.77f, -7.66f, 68.77f, -30.69f)
                curveToRelative(13.16f, -15.94f, 21.94f, -35.51f, 26.08f, -49.15f)
                curveToRelative(-40.51f, -24.52f, -66.59f, -4.78f, -67.72f, -3.89f)
                arcToRelative(6f, 6f, 0f, false, true, -7.48f, -9.38f)
                curveToRelative(0.37f, -0.3f, 9.39f, -7.43f, 24.76f, -10f)
                curveToRelative(13.86f, -2.31f, 35.92f, -1.3f, 62.36f, 16.67f)
                curveToRelative(47.14f, 32f, 73.88f, 20.47f, 74.14f, 20.35f)
                arcToRelative(6f, 6f, 0f, true, true, 5f, 10.92f)
                close()
            }
        }.build()
        return _PersonSimpleRun!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleRun: ImageVector? = null
