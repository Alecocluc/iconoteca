package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SteeringWheel: ImageVector
    get() {
        if (_SteeringWheel != null) {
            return _SteeringWheel!!
        }
        _SteeringWheel = ImageVector.Builder(
            name = "SteeringWheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveTo(46.43f, 166f)
                horizontalLineToRelative(44f)
                arcToRelative(2f, 2f, 0f, false, true, 1.87f, 1.3f)
                lineToRelative(18.33f, 49f)
                arcTo(90.3f, 90.3f, 0f, false, true, 46.43f, 166f)
                close()
                moveToRelative(98.87f, 50.32f)
                lineToRelative(18.37f, -49f)
                arcToRelative(2f, 2f, 0f, false, true, 1.88f, -1.3f)
                horizontalLineToRelative(44f)
                arcTo(90.29f, 90.29f, 0f, false, true, 145.3f, 216.32f)
                close()
                moveTo(214.17f, 154f)
                horizontalLineTo(165.55f)
                arcToRelative(14f, 14f, 0f, false, false, -13.11f, 9.09f)
                lineToRelative(-20.55f, 54.82f)
                curveToRelative(-1.29f, 0.06f, -2.59f, 0.09f, -3.89f, 0.09f)
                reflectiveCurveToRelative(-2.63f, 0f, -3.94f, -0.09f)
                lineToRelative(-20.5f, -54.81f)
                arcTo(14.06f, 14.06f, 0f, false, false, 90.45f, 154f)
                horizontalLineTo(41.83f)
                curveToRelative(-0.65f, -2.17f, -1.23f, -4.37f, -1.72f, -6.61f)
                arcToRelative(122f, 122f, 0f, false, true, 175.78f, 0f)
                curveTo(215.4f, 149.63f, 214.82f, 151.83f, 214.17f, 154f)
                close()
                moveTo(128f, 98f)
                arcToRelative(134.38f, 134.38f, 0f, false, false, -89.88f, 34.64f)
                curveTo(38f, 131.1f, 38f, 129.56f, 38f, 128f)
                arcToRelative(90f, 90f, 0f, false, true, 180f, 0f)
                curveToRelative(0f, 1.56f, 0f, 3.1f, -0.12f, 4.64f)
                arcTo(134.38f, 134.38f, 0f, false, false, 128f, 98f)
                close()
                moveToRelative(10f, 42f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 140f)
                close()
            }
        }.build()
        return _SteeringWheel!!
    }

@Suppress("ObjectPropertyName")
private var _SteeringWheel: ImageVector? = null
