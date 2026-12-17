package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Compost: ImageVector
    get() {
        if (_Compost != null) {
            return _Compost!!
        }
        _Compost = ImageVector.Builder(
            name = "Compost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.73f, 21.5f)
                curveToRelative(-4.95f, -0.14f, -9.08f, -4.27f, -9.22f, -9.22f)
                curveTo(2.35f, 6.91f, 6.67f, 2.5f, 12f, 2.5f)
                verticalLineTo(1.21f)
                curveToRelative(0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f)
                lineToRelative(2.79f, 2.79f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(-2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, -0.36f)
                verticalLineTo(5.5f)
                curveToRelative(-3.58f, 0f, -6.5f, 2.92f, -6.5f, 6.5f)
                curveToRelative(0f, 2.21f, 1.11f, 4.17f, 2.81f, 5.35f)
                curveToRelative(0.51f, -0.92f, 1.63f, -1.62f, 2.98f, -1.8f)
                curveToRelative(-0.09f, -0.69f, -0.26f, -1.42f, -0.49f, -2.03f)
                curveToRelative(-0.33f, 0.28f, -0.75f, 0.46f, -1.22f, 0.48f)
                curveToRelative(-1.14f, 0.05f, -2.08f, -0.99f, -2.08f, -2.13f)
                verticalLineToRelative(-0.86f)
                curveToRelative(0f, -0.29f, -0.05f, -0.57f, -0.14f, -0.83f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, 0.5f, -0.66f)
                curveToRelative(1.3f, 0.09f, 3.6f, 0.52f, 3.64f, 2.48f)
                curveToRelative(0f, 0.29f, -0.06f, 0.56f, -0.17f, 0.8f)
                curveToRelative(-0.42f, -0.32f, -0.86f, -0.6f, -1.33f, -0.8f)
                curveToRelative(0.58f, 0.43f, 1.37f, 1.37f, 2f, 2.6f)
                curveToRelative(0.67f, -1.62f, 1.68f, -3.27f, 3f, -4.6f)
                curveToRelative(-0.76f, 0.52f, -1.47f, 1.12f, -2.13f, 1.81f)
                curveToRelative(-0.26f, -0.42f, -0.4f, -0.93f, -0.36f, -1.47f)
                curveTo(12.59f, 9f, 13.79f, 8f, 15.13f, 8f)
                horizontalLineTo(16f)
                curveToRelative(0.56f, 0f, 0.97f, -0.14f, 1.28f, -0.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.44f)
                curveTo(17.99f, 9.87f, 17.56f, 13f, 15f, 13f)
                curveToRelative(-0.49f, 0f, -0.94f, -0.14f, -1.32f, -0.38f)
                curveToRelative(-0.24f, 0.64f, -0.59f, 1.76f, -0.76f, 2.96f)
                curveToRelative(1.26f, 0.22f, 2.28f, 0.89f, 2.77f, 1.77f)
                arcToRelative(6.514f, 6.514f, 0f, false, false, 2.79f, -4.87f)
                curveToRelative(0.02f, -0.26f, 0.23f, -0.48f, 0.5f, -0.48f)
                horizontalLineToRelative(1.82f)
                curveToRelative(0.47f, 0f, 0.71f, 0.24f, 0.69f, 0.52f)
                curveToRelative(-0.28f, 5.09f, -4.58f, 9.12f, -9.76f, 8.98f)
                close()
            }
        }.build()
        return _Compost!!
    }

@Suppress("ObjectPropertyName")
private var _Compost: ImageVector? = null
