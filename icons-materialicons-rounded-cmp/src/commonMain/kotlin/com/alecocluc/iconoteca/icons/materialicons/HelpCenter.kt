package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HelpCenter: ImageVector
    get() {
        if (_HelpCenter != null) {
            return _HelpCenter!!
        }
        _HelpCenter = ImageVector.Builder(
            name = "HelpCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-6.99f, 15f)
                curveToRelative(-0.7f, 0f, -1.26f, -0.56f, -1.26f, -1.26f)
                curveToRelative(0f, -0.71f, 0.56f, -1.25f, 1.26f, -1.25f)
                curveToRelative(0.71f, 0f, 1.25f, 0.54f, 1.25f, 1.25f)
                curveToRelative(-0.01f, 0.69f, -0.54f, 1.26f, -1.25f, 1.26f)
                close()
                moveToRelative(3.01f, -7.4f)
                curveToRelative(-0.76f, 1.11f, -1.48f, 1.46f, -1.87f, 2.17f)
                curveToRelative(-0.1f, 0.18f, -0.16f, 0.32f, -0.19f, 0.63f)
                curveToRelative(-0.05f, 0.45f, -0.45f, 0.78f, -0.9f, 0.78f)
                horizontalLineTo(12f)
                curveToRelative(-0.52f, 0f, -0.93f, -0.44f, -0.88f, -0.96f)
                curveToRelative(0.03f, -0.34f, 0.11f, -0.69f, 0.3f, -1.03f)
                curveToRelative(0.49f, -0.87f, 1.42f, -1.39f, 1.96f, -2.16f)
                curveToRelative(0.57f, -0.81f, 0.25f, -2.33f, -1.37f, -2.33f)
                curveToRelative(-0.71f, 0f, -1.18f, 0.36f, -1.47f, 0.79f)
                curveToRelative(-0.25f, 0.36f, -0.69f, 0.53f, -1.1f, 0.36f)
                arcToRelative(0.872f, 0.872f, 0f, false, true, -0.4f, -1.31f)
                curveTo(9.65f, 6.65f, 10.67f, 6f, 11.99f, 6f)
                curveToRelative(1.48f, 0f, 2.49f, 0.67f, 3.01f, 1.52f)
                curveToRelative(0.44f, 0.72f, 0.7f, 2.07f, 0.02f, 3.08f)
                close()
            }
        }.build()
        return _HelpCenter!!
    }

@Suppress("ObjectPropertyName")
private var _HelpCenter: ImageVector? = null
