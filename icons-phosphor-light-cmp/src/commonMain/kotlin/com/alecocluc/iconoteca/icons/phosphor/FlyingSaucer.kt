package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlyingSaucer: ImageVector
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
                moveTo(181.69f, 214.1f)
                arcToRelative(6f, 6f, 0f, true, true, -11.38f, 3.8f)
                lineToRelative(-8f, -24f)
                arcToRelative(6f, 6f, 0f, true, true, 11.38f, -3.8f)
                close()
                moveTo(128f, 186f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(192f)
                arcTo(6f, 6f, 0f, false, false, 128f, 186f)
                close()
                moveToRelative(-38.1f, 0.31f)
                arcToRelative(6f, 6f, 0f, false, false, -7.59f, 3.79f)
                lineToRelative(-8f, 24f)
                arcToRelative(6f, 6f, 0f, true, false, 11.38f, 3.8f)
                lineToRelative(8f, -24f)
                arcTo(6f, 6f, 0f, false, false, 89.9f, 186.31f)
                close()
                moveTo(246f, 112f)
                curveToRelative(0f, 15.37f, -12.94f, 29.39f, -36.44f, 39.46f)
                curveTo(187.67f, 160.84f, 158.71f, 166f, 128f, 166f)
                reflectiveCurveToRelative(-59.67f, -5.16f, -81.56f, -14.54f)
                curveTo(22.94f, 141.39f, 10f, 127.37f, 10f, 112f)
                curveToRelative(0f, -21.16f, 25.06f, -39.65f, 65.59f, -48.57f)
                arcToRelative(61.85f, 61.85f, 0f, false, true, 105.24f, 0.09f)
                curveTo(221.1f, 72.48f, 246f, 90.93f, 246f, 112f)
                close()
                moveTo(78f, 96.84f)
                verticalLineToRelative(3f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, 7.69f, 9.7f)
                arcTo(190.35f, 190.35f, 0f, false, false, 128f, 114f)
                arcToRelative(190.35f, 190.35f, 0f, false, false, 42.3f, -4.42f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, 7.69f, -9.7f)
                verticalLineTo(96f)
                arcToRelative(50f, 50f, 0f, false, false, -50f, -50f)
                horizontalLineToRelative(-0.67f)
                curveTo(100.13f, 46.36f, 78f, 69.16f, 78f, 96.84f)
                close()
                moveTo(234f, 112f)
                curveToRelative(0f, -13.33f, -18.38f, -26.61f, -46.8f, -34.52f)
                arcTo(62.24f, 62.24f, 0f, false, true, 190f, 96f)
                verticalLineToRelative(3.92f)
                arcToRelative(21.86f, 21.86f, 0f, false, true, -17f, 21.35f)
                arcTo(202f, 202f, 0f, false, true, 128f, 126f)
                arcToRelative(201.89f, 201.89f, 0f, false, true, -45f, -4.73f)
                arcTo(21.86f, 21.86f, 0f, false, true, 66f, 99.92f)
                horizontalLineToRelative(0f)
                verticalLineTo(96.85f)
                arcTo(63f, 63f, 0f, false, true, 69.08f, 77.4f)
                curveTo(40.49f, 85.3f, 22f, 98.62f, 22f, 112f)
                curveToRelative(0f, 10.12f, 10.63f, 20.48f, 29.17f, 28.43f)
                curveTo(71.59f, 149.18f, 98.88f, 154f, 128f, 154f)
                reflectiveCurveToRelative(56.41f, -4.82f, 76.83f, -13.57f)
                curveTo(223.37f, 132.48f, 234f, 122.12f, 234f, 112f)
                close()
            }
        }.build()
        return _FlyingSaucer!!
    }

@Suppress("ObjectPropertyName")
private var _FlyingSaucer: ImageVector? = null
