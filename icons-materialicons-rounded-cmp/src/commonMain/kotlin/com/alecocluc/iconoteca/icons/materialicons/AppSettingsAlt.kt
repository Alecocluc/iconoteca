package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AppSettingsAlt: ImageVector
    get() {
        if (_AppSettingsAlt != null) {
            return _AppSettingsAlt!!
        }
        _AppSettingsAlt = ImageVector.Builder(
            name = "AppSettingsAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                lineTo(7f, 1.01f)
                curveTo(5.9f, 1.01f, 5f, 1.9f, 5f, 3f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(4f, -6f)
                curveToRelative(0f, -0.13f, -0.02f, -0.26f, -0.04f, -0.39f)
                lineToRelative(0.64f, -0.48f)
                curveToRelative(0.2f, -0.15f, 0.26f, -0.44f, 0.13f, -0.66f)
                lineToRelative(-0.57f, -0.96f)
                arcToRelative(0.495f, 0.495f, 0f, false, false, -0.62f, -0.2f)
                lineToRelative(-0.72f, 0.3f)
                curveToRelative(-0.2f, -0.15f, -0.42f, -0.29f, -0.65f, -0.39f)
                lineToRelative(-0.1f, -0.77f)
                arcToRelative(0.505f, 0.505f, 0f, false, false, -0.49f, -0.44f)
                lineToRelative(-1.12f, -0.02f)
                curveToRelative(-0.26f, 0f, -0.47f, 0.18f, -0.5f, 0.44f)
                lineToRelative(-0.1f, 0.79f)
                curveToRelative(-0.24f, 0.1f, -0.45f, 0.23f, -0.65f, 0.39f)
                lineToRelative(-0.72f, -0.3f)
                curveToRelative(-0.23f, -0.1f, -0.5f, -0.01f, -0.62f, 0.2f)
                lineToRelative(-0.57f, 0.96f)
                curveToRelative(-0.13f, 0.22f, -0.08f, 0.5f, 0.13f, 0.66f)
                lineToRelative(0.64f, 0.48f)
                curveToRelative(-0.05f, 0.13f, -0.07f, 0.26f, -0.07f, 0.39f)
                reflectiveCurveToRelative(0.02f, 0.25f, 0.04f, 0.37f)
                lineToRelative(-0.64f, 0.49f)
                curveToRelative(-0.2f, 0.15f, -0.26f, 0.43f, -0.13f, 0.65f)
                lineToRelative(0.56f, 0.97f)
                curveToRelative(0.13f, 0.22f, 0.39f, 0.31f, 0.63f, 0.21f)
                lineToRelative(0.73f, -0.31f)
                curveToRelative(0.2f, 0.16f, 0.42f, 0.3f, 0.67f, 0.4f)
                lineToRelative(0.1f, 0.77f)
                curveToRelative(0.03f, 0.25f, 0.24f, 0.44f, 0.5f, 0.44f)
                horizontalLineToRelative(1.12f)
                curveToRelative(0.25f, 0f, 0.46f, -0.19f, 0.5f, -0.44f)
                lineToRelative(0.1f, -0.77f)
                curveToRelative(0.24f, -0.1f, 0.46f, -0.24f, 0.67f, -0.4f)
                lineToRelative(0.73f, 0.31f)
                curveToRelative(0.23f, 0.1f, 0.5f, 0.01f, 0.63f, -0.21f)
                lineToRelative(0.56f, -0.97f)
                curveToRelative(0.13f, -0.22f, 0.07f, -0.5f, -0.13f, -0.65f)
                lineToRelative(-0.64f, -0.49f)
                curveToRelative(-0.02f, -0.12f, 0f, -0.24f, 0f, -0.37f)
                close()
                moveToRelative(-3f, 1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _AppSettingsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _AppSettingsAlt: ImageVector? = null
