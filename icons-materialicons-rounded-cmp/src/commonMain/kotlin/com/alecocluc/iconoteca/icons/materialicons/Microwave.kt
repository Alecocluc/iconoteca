package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Microwave: ImageVector
    get() {
        if (_Microwave != null) {
            return _Microwave!!
        }
        _Microwave = ImageVector.Builder(
            name = "Microwave",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.15f, 9.97f)
                curveToRelative(-0.46f, -0.46f, -0.38f, -1.24f, 0.18f, -1.57f)
                curveToRelative(0.4f, -0.22f, 0.88f, -0.4f, 1.42f, -0.4f)
                curveToRelative(0.8f, 0f, 1.39f, 0.39f, 1.81f, 0.67f)
                curveToRelative(0.31f, 0.21f, 0.51f, 0.33f, 0.69f, 0.33f)
                curveToRelative(0.13f, 0f, 0.26f, -0.05f, 0.39f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 1.2f, 0.16f)
                curveToRelative(0.46f, 0.46f, 0.38f, 1.24f, -0.18f, 1.56f)
                curveToRelative(-0.39f, 0.23f, -0.87f, 0.4f, -1.41f, 0.4f)
                curveToRelative(-0.79f, 0f, -1.37f, -0.38f, -1.79f, -0.66f)
                curveToRelative(-0.33f, -0.22f, -0.52f, -0.34f, -0.71f, -0.34f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.39f, 0.12f)
                curveToRelative(-0.4f, 0.23f, -0.89f, 0.16f, -1.21f, -0.15f)
                close()
                moveTo(7.75f, 15f)
                curveToRelative(0.19f, 0f, 0.38f, 0.12f, 0.71f, 0.34f)
                curveToRelative(0.42f, 0.28f, 1f, 0.66f, 1.79f, 0.66f)
                curveToRelative(0.54f, 0f, 1.02f, -0.17f, 1.41f, -0.4f)
                curveToRelative(0.56f, -0.32f, 0.64f, -1.1f, 0.18f, -1.56f)
                arcToRelative(1f, 1f, 0f, false, false, -1.2f, -0.16f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.39f, 0.12f)
                curveToRelative(-0.18f, 0f, -0.38f, -0.12f, -0.69f, -0.33f)
                curveToRelative(-0.42f, -0.28f, -1.01f, -0.67f, -1.81f, -0.67f)
                curveToRelative(-0.54f, 0f, -1.02f, 0.18f, -1.42f, 0.4f)
                curveToRelative(-0.56f, 0.33f, -0.64f, 1.11f, -0.18f, 1.56f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, 0.16f)
                curveToRelative(0.14f, -0.07f, 0.27f, -0.12f, 0.4f, -0.12f)
                close()
                moveTo(22f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(10f)
                verticalLineTo(6f)
                close()
                moveToRelative(5f, 10f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Microwave!!
    }

@Suppress("ObjectPropertyName")
private var _Microwave: ImageVector? = null
