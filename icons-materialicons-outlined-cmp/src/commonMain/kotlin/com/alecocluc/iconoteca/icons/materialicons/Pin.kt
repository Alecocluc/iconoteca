package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Pin: ImageVector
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
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.49f, 10.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.15f)
                verticalLineTo(9f)
                horizontalLineToRelative(-0.87f)
                lineToRelative(-1.76f, 1.27f)
                lineToRelative(0.58f, 0.89f)
                close()
                moveToRelative(4.98f, -0.45f)
                curveToRelative(0.5f, 0f, 0.81f, 0.32f, 0.81f, 0.72f)
                curveToRelative(0f, 0.37f, -0.14f, 0.64f, -0.54f, 1.06f)
                curveToRelative(-0.36f, 0.38f, -1.06f, 1.08f, -2.13f, 2.15f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.89f)
                verticalLineToRelative(-0.99f)
                horizontalLineToRelative(-2.37f)
                lineToRelative(-0.03f, -0.05f)
                curveToRelative(0.68f, -0.68f, 1.15f, -1.14f, 1.4f, -1.39f)
                curveToRelative(0.61f, -0.6f, 0.92f, -1.22f, 0.92f, -1.86f)
                curveToRelative(0f, -0.24f, -0.05f, -1.04f, -0.91f, -1.48f)
                curveToRelative(-0.47f, -0.23f, -1.26f, -0.36f, -1.95f, -0.03f)
                curveToRelative(-0.82f, 0.39f, -0.99f, 1.13f, -1f, 1.15f)
                lineToRelative(1.01f, 0.42f)
                curveToRelative(0.1f, -0.33f, 0.38f, -0.72f, 0.9f, -0.72f)
                close()
                moveToRelative(5.52f, 3.89f)
                curveToRelative(-0.83f, 0f, -0.99f, -0.76f, -1.02f, -0.86f)
                lineToRelative(-1.03f, 0.41f)
                curveToRelative(0.45f, 1.59f, 2.01f, 1.51f, 2.05f, 1.51f)
                curveToRelative(1.2f, 0f, 1.68f, -0.72f, 1.76f, -0.85f)
                curveToRelative(0.32f, -0.49f, 0.36f, -1.24f, -0.01f, -1.76f)
                curveToRelative(-0.17f, -0.24f, -0.4f, -0.41f, -0.68f, -0.52f)
                verticalLineToRelative(-0.07f)
                curveToRelative(0.2f, -0.1f, 0.37f, -0.26f, 0.52f, -0.48f)
                curveToRelative(0.26f, -0.41f, 0.31f, -1.07f, -0.02f, -1.57f)
                curveToRelative(-0.08f, -0.11f, -0.53f, -0.75f, -1.62f, -0.75f)
                curveToRelative(-1.26f, 0f, -1.74f, 0.9f, -1.85f, 1.24f)
                lineToRelative(0.99f, 0.41f)
                curveToRelative(0.11f, -0.32f, 0.35f, -0.64f, 0.85f, -0.64f)
                curveToRelative(0.44f, 0f, 0.75f, 0.26f, 0.75f, 0.65f)
                curveToRelative(0f, 0.58f, -0.55f, 0.72f, -0.88f, 0.72f)
                horizontalLineToRelative(-0.46f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.56f, 0f, 1.04f, 0.24f, 1.04f, 0.79f)
                curveToRelative(0f, 0.49f, -0.48f, 0.77f, -0.89f, 0.77f)
                close()
            }
        }.build()
        return _Pin!!
    }

@Suppress("ObjectPropertyName")
private var _Pin: ImageVector? = null
