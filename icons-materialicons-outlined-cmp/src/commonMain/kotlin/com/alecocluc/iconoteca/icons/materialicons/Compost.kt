package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Compost: ImageVector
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
                moveTo(12.87f, 11.81f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 8f)
                horizontalLineToRelative(1f)
                curveToRelative(1.51f, 0f, 2f, -1f, 2f, -1f)
                reflectiveCurveToRelative(0.55f, 6f, -3f, 6f)
                curveToRelative(-0.49f, 0f, -0.94f, -0.14f, -1.32f, -0.38f)
                curveToRelative(-0.24f, 0.64f, -0.59f, 1.76f, -0.76f, 2.96f)
                curveToRelative(1.26f, 0.22f, 2.28f, 0.89f, 2.77f, 1.77f)
                arcTo(6.505f, 6.505f, 0f, false, false, 18.5f, 12f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, 5.24f, -4.26f, 9.5f, -9.5f, 9.5f)
                reflectiveCurveTo(2.5f, 17.24f, 2.5f, 12f)
                reflectiveCurveTo(6.76f, 2.5f, 12f, 2.5f)
                verticalLineTo(0f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
                verticalLineTo(5.5f)
                curveToRelative(-3.58f, 0f, -6.5f, 2.92f, -6.5f, 6.5f)
                curveToRelative(0f, 2.21f, 1.11f, 4.17f, 2.81f, 5.35f)
                curveToRelative(0.51f, -0.92f, 1.63f, -1.62f, 2.98f, -1.8f)
                curveToRelative(-0.09f, -0.69f, -0.26f, -1.42f, -0.49f, -2.03f)
                curveToRelative(-0.35f, 0.3f, -0.8f, 0.48f, -1.3f, 0.48f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-0.99f)
                curveToRelative(0f, -0.56f, -0.19f, -1.09f, -0.5f, -1.51f)
                curveToRelative(0f, 0f, 4.45f, -0.23f, 4.5f, 2.5f)
                curveToRelative(0f, 0.29f, -0.06f, 0.56f, -0.17f, 0.8f)
                curveToRelative(-0.42f, -0.32f, -0.86f, -0.6f, -1.33f, -0.8f)
                curveToRelative(0.58f, 0.43f, 1.37f, 1.37f, 2f, 2.6f)
                curveToRelative(0.67f, -1.62f, 1.68f, -3.27f, 3f, -4.6f)
                curveToRelative(-0.76f, 0.52f, -1.47f, 1.12f, -2.13f, 1.81f)
                close()
            }
        }.build()
        return _Compost!!
    }

@Suppress("ObjectPropertyName")
private var _Compost: ImageVector? = null
