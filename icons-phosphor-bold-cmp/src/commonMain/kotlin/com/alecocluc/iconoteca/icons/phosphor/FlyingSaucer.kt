package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FlyingSaucer: ImageVector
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
                moveTo(187.38f, 212.21f)
                arcToRelative(12f, 12f, 0f, true, true, -22.76f, 7.58f)
                lineToRelative(-8f, -24f)
                arcToRelative(12f, 12f, 0f, true, true, 22.76f, -7.58f)
                close()
                moveTo(128f, 184f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(196f)
                arcTo(12f, 12f, 0f, false, false, 128f, 184f)
                close()
                moveToRelative(-36.21f, -3.38f)
                arcToRelative(12f, 12f, 0f, false, false, -15.17f, 7.59f)
                lineToRelative(-8f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 22.76f, 7.58f)
                lineToRelative(8f, -24f)
                arcTo(12f, 12f, 0f, false, false, 91.79f, 180.62f)
                close()
                moveTo(252f, 112f)
                curveToRelative(0f, 17.92f, -14.23f, 33.89f, -40.08f, 45f)
                curveToRelative(-22.61f, 9.69f, -52.42f, 15f, -83.92f, 15f)
                reflectiveCurveToRelative(-61.31f, -5.34f, -83.92f, -15f)
                curveTo(18.23f, 145.89f, 4f, 129.92f, 4f, 112f)
                curveTo(4f, 87.94f, 29.28f, 68f, 71.91f, 58.11f)
                arcTo(67.61f, 67.61f, 0f, false, true, 175.77f, 47.6f)
                arcToRelative(69.05f, 69.05f, 0f, false, true, 8.79f, 10.62f)
                curveTo(226.9f, 68.14f, 252f, 88.05f, 252f, 112f)
                close()
                moveTo(84f, 96.83f)
                verticalLineToRelative(3f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 3.87f)
                arcTo(184.32f, 184.32f, 0f, false, false, 128f, 108f)
                arcToRelative(184.32f, 184.32f, 0f, false, false, 41f, -4.27f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -3.87f)
                verticalLineTo(96f)
                arcToRelative(44f, 44f, 0f, false, false, -44f, -44f)
                horizontalLineToRelative(-0.59f)
                curveTo(103.47f, 52.31f, 84f, 72.43f, 84f, 96.83f)
                close()
                moveTo(228f, 112f)
                curveToRelative(0f, -6.64f, -7.65f, -12.76f, -12.21f, -15.83f)
                arcToRelative(91.73f, 91.73f, 0f, false, false, -20.48f, -9.88f)
                arcTo(69.47f, 69.47f, 0f, false, true, 196f, 96f)
                verticalLineToRelative(3.93f)
                arcToRelative(27.84f, 27.84f, 0f, false, true, -21.66f, 27.19f)
                arcTo(207.92f, 207.92f, 0f, false, true, 128f, 132f)
                arcToRelative(207.92f, 207.92f, 0f, false, true, -46.33f, -4.88f)
                arcTo(27.84f, 27.84f, 0f, false, true, 60f, 99.94f)
                horizontalLineToRelative(0f)
                verticalLineTo(96.87f)
                arcToRelative(70.37f, 70.37f, 0f, false, true, 0.82f, -10.63f)
                arcToRelative(92.39f, 92.39f, 0f, false, false, -20.53f, 9.88f)
                curveTo(35.7f, 99.19f, 28f, 105.34f, 28f, 112f)
                curveToRelative(0f, 14.68f, 39f, 36f, 100f, 36f)
                reflectiveCurveTo(228f, 126.68f, 228f, 112f)
                close()
            }
        }.build()
        return _FlyingSaucer!!
    }

@Suppress("ObjectPropertyName")
private var _FlyingSaucer: ImageVector? = null
