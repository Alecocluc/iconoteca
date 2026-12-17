package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonSimpleRun: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 88f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 152f, 88f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 152f, 40f)
                close()
                moveToRelative(67.31f, 100.68f)
                curveToRelative(-0.61f, 0.28f, -7.49f, 3.28f, -19.67f, 3.28f)
                curveToRelative(-13.85f, 0f, -34.55f, -3.88f, -60.69f, -20f)
                arcToRelative(169.31f, 169.31f, 0f, false, true, -15.41f, 32.34f)
                arcToRelative(104.29f, 104.29f, 0f, false, true, 31.31f, 15.81f)
                curveTo(173.92f, 186.65f, 184f, 207.35f, 184f, 232f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                curveToRelative(0f, -41.7f, -34.69f, -56.71f, -54.14f, -61.85f)
                curveToRelative(-0.55f, 0.7f, -1.12f, 1.41f, -1.69f, 2.1f)
                curveToRelative(-19.64f, 23.8f, -44.25f, 36.18f, -71.63f, 36.18f)
                arcTo(92.29f, 92.29f, 0f, false, true, 31.2f, 208f)
                arcTo(8f, 8f, 0f, false, true, 32.8f, 192f)
                curveToRelative(25.92f, 2.59f, 48.47f, -7.49f, 67f, -30f)
                curveToRelative(12.49f, -15.14f, 21f, -33.61f, 25.25f, -47f)
                curveTo(86.13f, 92.34f, 61.27f, 111.63f, 61f, 111.84f)
                arcTo(8f, 8f, 0f, true, true, 51f, 99.36f)
                curveToRelative(1.5f, -1.2f, 37.22f, -29f, 89.51f, 6.57f)
                curveToRelative(45.47f, 30.91f, 71.93f, 20.31f, 72.18f, 20.19f)
                arcToRelative(8f, 8f, 0f, true, true, 6.63f, 14.56f)
                close()
            }
        }.build()
        return _PersonSimpleRun!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleRun: ImageVector? = null
