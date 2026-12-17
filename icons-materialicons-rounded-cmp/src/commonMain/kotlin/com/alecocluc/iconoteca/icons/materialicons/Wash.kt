package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Wash: ImageVector
    get() {
        if (_Wash != null) {
            return _Wash!!
        }
        _Wash = ImageVector.Builder(
            name = "Wash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.94f, 11.79f)
                curveToRelative(-0.6f, 0.56f, -0.94f, 1.35f, -0.94f, 2.18f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(13.68f)
                curveToRelative(0.65f, 0f, 1.25f, -0.47f, 1.32f, -1.12f)
                curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f)
                horizontalLineTo(12.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7.18f)
                curveToRelative(0.65f, 0f, 1.25f, -0.47f, 1.32f, -1.12f)
                curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f)
                horizontalLineTo(12.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8.18f)
                curveToRelative(0.65f, 0f, 1.25f, -0.47f, 1.32f, -1.12f)
                curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f)
                horizontalLineTo(12.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6.18f)
                curveToRelative(0.65f, 0f, 1.25f, -0.47f, 1.32f, -1.12f)
                curveToRelative(0.08f, -0.75f, -0.51f, -1.38f, -1.24f, -1.38f)
                horizontalLineToRelative(-9.9f)
                lineToRelative(1.49f, -2.61f)
                arcToRelative(1.065f, 1.065f, 0f, false, false, -0.12f, -1.23f)
                lineToRelative(-0.42f, -0.45f)
                curveToRelative(-0.38f, -0.39f, -1.01f, -0.41f, -1.41f, -0.03f)
                lineToRelative(-6.46f, 6.11f)
                close()
                moveTo(18.5f, 8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21f, 5.5f)
                curveToRelative(0f, -1.25f, -1.41f, -3.16f, -2.11f, -4.04f)
                arcToRelative(0.489f, 0.489f, 0f, false, false, -0.77f, 0f)
                curveTo(17.41f, 2.34f, 16f, 4.25f, 16f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 8f)
                close()
                moveToRelative(-5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.56f, -0.67f, -1.49f, -1.11f, -2.04f)
                arcToRelative(0.489f, 0.489f, 0f, false, false, -0.77f, 0f)
                curveTo(12.67f, 6.01f, 12f, 6.94f, 12f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
