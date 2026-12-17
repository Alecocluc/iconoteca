package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.FlyingSaucer: ImageVector
    get() {
        if (_FlyingSaucer != null) {
            return _FlyingSaucer!!
        }
        _FlyingSaucer = ImageVector.Builder(
            name = "FlyingSaucer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183.59f, 213.47f)
                arcToRelative(8f, 8f, 0f, false, true, -15.18f, 5.06f)
                lineToRelative(-8f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, -5.06f)
                close()
                moveTo(128f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                arcTo(8f, 8f, 0f, false, false, 128f, 184f)
                close()
                moveToRelative(-37.47f, 0.41f)
                arcToRelative(8f, 8f, 0f, false, false, -10.12f, 5.06f)
                lineToRelative(-8f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 15.18f, 5.06f)
                lineToRelative(8f, -24f)
                arcTo(8f, 8f, 0f, false, false, 90.53f, 184.41f)
                close()
                moveTo(248f, 112f)
                curveToRelative(0f, 16.22f, -13.37f, 30.89f, -37.65f, 41.29f)
                curveTo(188.22f, 162.78f, 159f, 168f, 128f, 168f)
                reflectiveCurveToRelative(-60.22f, -5.22f, -82.35f, -14.71f)
                curveTo(21.37f, 142.89f, 8f, 128.22f, 8f, 112f)
                curveToRelative(0f, -8.37f, 3.67f, -20.79f, 21.17f, -32.5f)
                curveToRelative(11.37f, -7.61f, 26.94f, -13.76f, 45.18f, -17.85f)
                arcTo(63.64f, 63.64f, 0f, false, true, 173f, 50.45f)
                arcToRelative(64.84f, 64.84f, 0f, false, true, 9.11f, 11.3f)
                curveTo(223.43f, 71.09f, 248f, 89.74f, 248f, 112f)
                close()
                moveTo(80f, 96.83f)
                verticalLineToRelative(3f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 6.13f, 7.76f)
                arcTo(188.24f, 188.24f, 0f, false, false, 128f, 112f)
                arcToRelative(188.09f, 188.09f, 0f, false, false, 41.85f, -4.37f)
                arcTo(7.93f, 7.93f, 0f, false, false, 176f, 99.87f)
                verticalLineTo(96f)
                arcToRelative(48f, 48f, 0f, false, false, -48.64f, -48f)
                curveTo(101.25f, 48.34f, 80f, 70.25f, 80f, 96.83f)
                close()
                moveTo(232f, 112f)
                curveToRelative(0f, -11.7f, -16.63f, -23.89f, -41.9f, -31.59f)
                arcTo(64.68f, 64.68f, 0f, false, true, 192f, 96f)
                verticalLineToRelative(3.92f)
                arcToRelative(23.86f, 23.86f, 0f, false, true, -18.56f, 23.3f)
                arcTo(204.05f, 204.05f, 0f, false, true, 128f, 128f)
                arcToRelative(204.15f, 204.15f, 0f, false, true, -45.44f, -4.78f)
                arcTo(23.86f, 23.86f, 0f, false, true, 64f, 99.92f)
                horizontalLineToRelative(0f)
                verticalLineTo(96.86f)
                arcToRelative(65.28f, 65.28f, 0f, false, true, 2.13f, -16.52f)
                curveTo(40.72f, 88f, 24f, 100.25f, 24f, 112f)
                curveToRelative(0f, 18.92f, 42.71f, 40f, 104f, 40f)
                reflectiveCurveTo(232f, 130.92f, 232f, 112f)
                close()
            }
        }.build()
        return _FlyingSaucer!!
    }

@Suppress("ObjectPropertyName")
private var _FlyingSaucer: ImageVector? = null
