package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseLightning20: ImageVector
    get() {
        if (_DatabaseLightning20 != null) {
            return _DatabaseLightning20!!
        }
        _DatabaseLightning20 = ImageVector.Builder(
            name = "DatabaseLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                curveToRelative(3.31f, 0f, 6f, -1.34f, 6f, -3f)
                reflectiveCurveToRelative(-2.69f, -3f, -6f, -3f)
                reflectiveCurveToRelative(-6f, 1.34f, -6f, 3f)
                reflectiveCurveToRelative(2.69f, 3f, 6f, 3f)
                close()
                moveToRelative(4.69f, 0.02f)
                curveToRelative(0.47f, -0.24f, 0.93f, -0.54f, 1.31f, -0.9f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.92f)
                curveToRelative(-0.6f, 0f, -1.15f, 0.36f, -1.38f, 0.92f)
                lineToRelative(-2.08f, 5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12f, 17f)
                horizontalLineToRelative(0.47f)
                lineToRelative(-0.2f, 0.78f)
                curveToRelative(-0.7f, 0.14f, -1.46f, 0.22f, -2.27f, 0.22f)
                curveToRelative(-3.31f, 0f, -6f, -1.34f, -6f, -3f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
                moveTo(13.11f, 16f)
                curveToRelative(0.33f, 0f, 0.57f, 0.3f, 0.49f, 0.62f)
                lineToRelative(-0.44f, 1.74f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.66f)
                lineToRelative(0.56f, -1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                horizontalLineToRelative(1.11f)
                close()
            }
        }.build()
        return _DatabaseLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseLightning20: ImageVector? = null
