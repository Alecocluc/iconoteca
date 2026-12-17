package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Grass: ImageVector
    get() {
        if (_Grass != null) {
            return _Grass!!
        }
        _Grass = ImageVector.Builder(
            name = "Grass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.64f, 11.02f)
                arcToRelative(10.02f, 10.02f, 0f, false, true, 2.56f, -3.83f)
                curveToRelative(0.38f, -0.36f, 0.04f, -1f, -0.46f, -0.85f)
                curveToRelative(-3.32f, 0.98f, -5.75f, 4.05f, -5.74f, 7.69f)
                curveToRelative(0.95f, -1.28f, 2.2f, -2.31f, 3.64f, -3.01f)
                close()
                moveToRelative(-4.22f, -2.17f)
                arcToRelative(8.556f, 8.556f, 0f, false, false, -2.96f, -3.87f)
                curveToRelative(-0.42f, -0.3f, -0.96f, 0.19f, -0.72f, 0.65f)
                curveTo(8.54f, 7.15f, 9f, 8.88f, 9f, 10.71f)
                curveToRelative(0f, 0.21f, -0.03f, 0.41f, -0.04f, 0.61f)
                curveToRelative(0.43f, 0.24f, 0.83f, 0.52f, 1.22f, 0.82f)
                arcToRelative(9.91f, 9.91f, 0f, false, true, 1.24f, -3.29f)
                close()
                moveTo(12f, 20f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4.75f)
                arcToRelative(8.027f, 8.027f, 0f, false, false, -4f, -5.06f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, -0.26f, -0.44f)
                curveToRelative(0f, -0.27f, 0.22f, -0.49f, 0.49f, -0.5f)
                horizontalLineTo(4f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                close()
                moveToRelative(8.26f, -7.06f)
                arcToRelative(7.995f, 7.995f, 0f, false, false, -4f, 5.06f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-7f)
                curveToRelative(0f, -0.68f, -0.07f, -1.35f, -0.2f, -2f)
                curveToRelative(-0.15f, -0.72f, -0.38f, -1.42f, -0.67f, -2.07f)
                arcTo(7.97f, 7.97f, 0f, false, true, 20f, 12f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.5f)
                curveToRelative(0.01f, 0.19f, -0.1f, 0.35f, -0.25f, 0.44f)
                close()
            }
        }.build()
        return _Grass!!
    }

@Suppress("ObjectPropertyName")
private var _Grass: ImageVector? = null
