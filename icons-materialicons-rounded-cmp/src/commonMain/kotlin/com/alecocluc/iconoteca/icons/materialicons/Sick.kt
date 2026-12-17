package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sick: ImageVector
    get() {
        if (_Sick != null) {
            return _Sick!!
        }
        _Sick = ImageVector.Builder(
            name = "Sick",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 7f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                curveToRelative(0f, -0.78f, 0.99f, -2.44f, 1.58f, -3.36f)
                curveToRelative(0.2f, -0.31f, 0.64f, -0.31f, 0.84f, 0f)
                curveTo(22.01f, 4.56f, 23f, 6.22f, 23f, 7f)
                close()
                moveToRelative(-1.14f, 3.38f)
                curveToRelative(0.08f, 0.53f, 0.14f, 1.07f, 0.14f, 1.62f)
                curveToRelative(0f, 5.52f, -4.48f, 10f, -10.01f, 10f)
                curveTo(6.47f, 22f, 2f, 17.52f, 2f, 12f)
                reflectiveCurveTo(6.47f, 2f, 11.99f, 2f)
                curveToRelative(2.45f, 0f, 4.69f, 0.88f, 6.43f, 2.34f)
                curveToRelative(-0.51f, 0.95f, -0.92f, 1.93f, -0.92f, 2.66f)
                curveToRelative(0f, 1.93f, 1.57f, 3.5f, 3.5f, 3.5f)
                curveToRelative(0.3f, 0f, 0.58f, -0.05f, 0.86f, -0.12f)
                close()
                moveToRelative(-7.83f, -0.35f)
                lineToRelative(1.06f, 1.06f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.53f, -0.53f)
                lineToRelative(0.53f, -0.53f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                reflectiveCurveToRelative(-0.77f, -0.29f, -1.06f, 0f)
                lineToRelative(-1.06f, 1.06f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                close()
                moveTo(8.38f, 9.5f)
                lineToRelative(-0.53f, 0.53f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineTo(8.91f, 7.91f)
                curveToRelative(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0f)
                reflectiveCurveToRelative(-0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(0.53f, 0.53f)
                close()
                moveToRelative(8.09f, 6.3f)
                curveToRelative(-1f, -1.39f, -2.62f, -2.3f, -4.47f, -2.3f)
                curveToRelative(-0.87f, 0f, -1.69f, 0.2f, -2.43f, 0.56f)
                lineTo(5.99f, 12f)
                curveToRelative(0f, -0.52f, -0.26f, -1.02f, -0.74f, -1.29f)
                arcToRelative(1.503f, 1.503f, 0f, false, false, -1.73f, 2.44f)
                curveToRelative(0.52f, 0.44f, 1.2f, 0.45f, 1.72f, 0.16f)
                lineToRelative(2.97f, 1.72f)
                curveToRelative(-0.25f, 0.24f, -0.48f, 0.5f, -0.68f, 0.78f)
                curveToRelative(-0.36f, 0.49f, 0f, 1.19f, 0.62f, 1.19f)
                curveToRelative(0.23f, 0f, 0.46f, -0.1f, 0.6f, -0.3f)
                curveToRelative(0.72f, -1.02f, 1.9f, -1.7f, 3.25f, -1.7f)
                reflectiveCurveToRelative(2.53f, 0.68f, 3.25f, 1.7f)
                arcToRelative(0.759f, 0.759f, 0f, false, false, 1.22f, -0.9f)
                close()
            }
        }.build()
        return _Sick!!
    }

@Suppress("ObjectPropertyName")
private var _Sick: ImageVector? = null
