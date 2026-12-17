package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Pin: ImageVector
    get() {
        if (_Pin != null) {
            return _Pin!!
        }
        _Pin = ImageVector.Builder(
            name = "Pin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7.64f, 14.47f)
                curveToRelative(0f, 0.29f, -0.24f, 0.53f, -0.53f, 0.53f)
                horizontalLineToRelative(-0.09f)
                curveToRelative(-0.29f, 0f, -0.53f, -0.24f, -0.53f, -0.53f)
                verticalLineTo(10.5f)
                lineToRelative(-0.45f, 0.33f)
                arcToRelative(0.534f, 0.534f, 0f, false, true, -0.63f, -0.86f)
                lineToRelative(1.19f, -0.85f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, 1.04f, 0.54f)
                verticalLineToRelative(4.81f)
                close()
                moveToRelative(5.37f, 0.53f)
                horizontalLineToRelative(-2.67f)
                curveToRelative(-0.4f, 0f, -0.72f, -0.32f, -0.72f, -0.72f)
                curveToRelative(0f, -0.19f, 0.08f, -0.38f, 0.21f, -0.51f)
                curveToRelative(0.95f, -0.95f, 1.58f, -1.58f, 1.92f, -1.94f)
                curveToRelative(0.4f, -0.42f, 0.54f, -0.69f, 0.54f, -1.06f)
                curveToRelative(0f, -0.4f, -0.31f, -0.72f, -0.81f, -0.72f)
                curveToRelative(-0.34f, 0f, -0.57f, 0.16f, -0.72f, 0.37f)
                curveToRelative(-0.15f, 0.2f, -0.41f, 0.26f, -0.64f, 0.16f)
                arcToRelative(0.548f, 0.548f, 0f, false, true, -0.22f, -0.85f)
                curveToRelative(0.15f, -0.19f, 0.37f, -0.38f, 0.67f, -0.53f)
                curveToRelative(0.69f, -0.33f, 1.48f, -0.2f, 1.95f, 0.03f)
                curveToRelative(0.86f, 0.44f, 0.91f, 1.24f, 0.91f, 1.48f)
                curveToRelative(0f, 0.64f, -0.31f, 1.26f, -0.92f, 1.86f)
                curveToRelative(-0.25f, 0.25f, -0.72f, 0.71f, -1.4f, 1.39f)
                lineToRelative(0.03f, 0.05f)
                horizontalLineToRelative(1.88f)
                curveToRelative(0.27f, 0f, 0.49f, 0.22f, 0.49f, 0.49f)
                reflectiveCurveToRelative(-0.23f, 0.5f, -0.5f, 0.5f)
                close()
                moveToRelative(5.74f, -0.85f)
                curveToRelative(-0.08f, 0.13f, -0.56f, 0.85f, -1.76f, 0.85f)
                curveToRelative(-0.03f, 0f, -1.23f, 0.06f, -1.83f, -0.98f)
                curveToRelative(-0.15f, -0.26f, -0.04f, -0.6f, 0.24f, -0.71f)
                lineToRelative(0.12f, -0.05f)
                curveToRelative(0.22f, -0.09f, 0.47f, -0.01f, 0.59f, 0.19f)
                curveToRelative(0.14f, 0.24f, 0.39f, 0.49f, 0.88f, 0.49f)
                curveToRelative(0.41f, 0f, 0.89f, -0.28f, 0.89f, -0.77f)
                curveToRelative(0f, -0.55f, -0.48f, -0.79f, -1.04f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.49f, -0.5f)
                curveToRelative(0f, -0.26f, 0.2f, -0.47f, 0.45f, -0.49f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0.33f, 0f, 0.88f, -0.14f, 0.88f, -0.72f)
                curveToRelative(0f, -0.39f, -0.31f, -0.65f, -0.75f, -0.65f)
                curveToRelative(-0.32f, 0f, -0.53f, 0.13f, -0.67f, 0.3f)
                curveToRelative(-0.14f, 0.18f, -0.37f, 0.26f, -0.58f, 0.17f)
                lineToRelative(-0.08f, -0.03f)
                curveToRelative(-0.3f, -0.12f, -0.4f, -0.5f, -0.2f, -0.75f)
                curveToRelative(0.27f, -0.35f, 0.76f, -0.7f, 1.54f, -0.7f)
                curveToRelative(1.09f, 0f, 1.54f, 0.64f, 1.62f, 0.75f)
                curveToRelative(0.33f, 0.5f, 0.28f, 1.16f, 0.02f, 1.57f)
                curveToRelative(-0.15f, 0.22f, -0.32f, 0.38f, -0.52f, 0.48f)
                verticalLineToRelative(0.07f)
                curveToRelative(0.28f, 0.11f, 0.51f, 0.28f, 0.68f, 0.52f)
                curveToRelative(0.37f, 0.52f, 0.33f, 1.27f, 0.01f, 1.76f)
                close()
            }
        }.build()
        return _Pin!!
    }

@Suppress("ObjectPropertyName")
private var _Pin: ImageVector? = null
