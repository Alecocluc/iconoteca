package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sailing: ImageVector
    get() {
        if (_Sailing != null) {
            return _Sailing!!
        }
        _Sailing = ImageVector.Builder(
            name = "Sailing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 13f)
                verticalLineTo(3.59f)
                curveToRelative(0f, -0.49f, -0.63f, -0.69f, -0.91f, -0.29f)
                lineToRelative(-6.54f, 9.41f)
                curveToRelative(-0.23f, 0.33f, 0.01f, 0.79f, 0.41f, 0.79f)
                horizontalLineToRelative(6.54f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                close()
                moveToRelative(9.99f, -0.02f)
                curveTo(20.72f, 7.07f, 15.9f, 2.32f, 13.4f, 1.23f)
                curveToRelative(-0.37f, -0.16f, -0.77f, 0.2f, -0.67f, 0.59f)
                curveToRelative(0.3f, 1.13f, 0.76f, 3.28f, 0.76f, 5.68f)
                curveToRelative(0f, 2.44f, -0.49f, 4.39f, -0.78f, 5.35f)
                curveToRelative(-0.1f, 0.32f, 0.14f, 0.65f, 0.48f, 0.65f)
                horizontalLineToRelative(7.28f)
                curveToRelative(0.29f, 0f, 0.53f, -0.24f, 0.52f, -0.52f)
                close()
                moveTo(20.62f, 15f)
                horizontalLineTo(3.38f)
                curveToRelative(-0.73f, 0f, -1.22f, 0.76f, -0.92f, 1.42f)
                curveToRelative(0.43f, 0.92f, 1.07f, 1.71f, 1.86f, 2.31f)
                curveToRelative(0.38f, -0.16f, 0.74f, -0.38f, 1.06f, -0.63f)
                curveToRelative(0.35f, -0.29f, 0.87f, -0.29f, 1.23f, 0f)
                curveToRelative(0.67f, 0.53f, 1.49f, 0.9f, 2.39f, 0.9f)
                curveToRelative(0.9f, 0f, 1.72f, -0.37f, 2.39f, -0.91f)
                curveToRelative(0.35f, -0.28f, 0.87f, -0.28f, 1.22f, 0f)
                curveToRelative(0.67f, 0.54f, 1.49f, 0.91f, 2.39f, 0.91f)
                curveToRelative(0.9f, 0f, 1.72f, -0.37f, 2.39f, -0.91f)
                curveToRelative(0.35f, -0.29f, 0.87f, -0.28f, 1.23f, 0f)
                curveToRelative(0.32f, 0.26f, 0.67f, 0.48f, 1.06f, 0.63f)
                curveToRelative(0.79f, -0.6f, 1.43f, -1.39f, 1.86f, -2.31f)
                curveToRelative(0.3f, -0.65f, -0.19f, -1.41f, -0.92f, -1.41f)
                close()
                moveTo(22f, 22f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                curveToRelative(-0.87f, 0f, -1.73f, -0.24f, -2.53f, -0.7f)
                arcToRelative(0.954f, 0.954f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-1.59f, 0.9f, -3.47f, 0.9f, -5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-1.59f, 0.9f, -3.47f, 0.9f, -5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.94f, 0f)
                curveToRelative(-0.8f, 0.46f, -1.66f, 0.7f, -2.53f, 0.7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                curveToRelative(1.15f, 0f, 2.3f, -0.31f, 3.33f, -0.94f)
                curveToRelative(1.66f, 1.11f, 3.78f, 1.01f, 5.58f, 0.14f)
                arcToRelative(6.36f, 6.36f, 0f, false, false, 6.09f, 0.05f)
                curveToRelative(0.95f, 0.5f, 1.97f, 0.75f, 3f, 0.75f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
            }
        }.build()
        return _Sailing!!
    }

@Suppress("ObjectPropertyName")
private var _Sailing: ImageVector? = null
