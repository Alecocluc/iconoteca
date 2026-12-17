package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Snowboarding: ImageVector
    get() {
        if (_Snowboarding != null) {
            return _Snowboarding!!
        }
        _Snowboarding = ImageVector.Builder(
            name = "Snowboarding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveTo(6.35f, 9.53f)
                curveToRelative(0.47f, 0.29f, 1.09f, 0.15f, 1.38f, -0.32f)
                lineTo(9.1f, 7f)
                horizontalLineToRelative(2.35f)
                lineToRelative(-2.51f, 3.99f)
                curveToRelative(-0.28f, 0.45f, -0.37f, 1f, -0.25f, 1.52f)
                lineTo(9.5f, 16f)
                lineTo(6f, 18.35f)
                lineToRelative(-0.47f, -0.1f)
                curveToRelative(-0.96f, -0.2f, -1.71f, -0.85f, -2.1f, -1.67f)
                arcToRelative(0.744f, 0.744f, 0f, false, false, -0.51f, -0.42f)
                curveToRelative(-0.43f, -0.09f, -0.82f, 0.2f, -0.9f, 0.58f)
                curveToRelative(-0.04f, 0.14f, -0.02f, 0.31f, 0.05f, 0.46f)
                curveToRelative(0.58f, 1.24f, 1.71f, 2.2f, 3.15f, 2.51f)
                lineToRelative(12.63f, 2.69f)
                curveToRelative(1.44f, 0.31f, 2.86f, -0.11f, 3.9f, -1.01f)
                curveToRelative(0.13f, -0.11f, 0.21f, -0.26f, 0.24f, -0.41f)
                curveToRelative(0.08f, -0.38f, -0.16f, -0.8f, -0.59f, -0.89f)
                arcToRelative(0.748f, 0.748f, 0f, false, false, -0.64f, 0.17f)
                curveToRelative(-0.69f, 0.6f, -1.64f, 0.88f, -2.6f, 0.67f)
                lineTo(17f, 20.69f)
                lineToRelative(-0.88f, -5.43f)
                curveToRelative(-0.08f, -0.49f, -0.34f, -0.93f, -0.72f, -1.24f)
                lineToRelative(-2.72f, -2.19f)
                lineToRelative(1.8f, -2.89f)
                arcToRelative(6.507f, 6.507f, 0f, false, false, 4.39f, 2.96f)
                curveToRelative(0.6f, 0.11f, 1.13f, -0.39f, 1.13f, -1f)
                curveToRelative(0f, -0.48f, -0.35f, -0.89f, -0.83f, -0.98f)
                arcToRelative(4.503f, 4.503f, 0f, false, true, -3.3f, -2.64f)
                lineToRelative(-0.52f, -1.21f)
                curveTo(15.16f, 5.64f, 14.61f, 5f, 13.7f, 5f)
                horizontalLineTo(9.11f)
                curveToRelative(-0.69f, 0f, -1.33f, 0.36f, -1.7f, 0.94f)
                lineTo(6.03f, 8.15f)
                curveToRelative(-0.29f, 0.47f, -0.15f, 1.09f, 0.32f, 1.38f)
                close()
                moveToRelative(2.38f, 9.4f)
                lineToRelative(2.25f, -1.51f)
                curveToRelative(0.47f, -0.32f, 0.73f, -0.88f, 0.65f, -1.44f)
                lineToRelative(-0.32f, -2.4f)
                lineToRelative(2.84f, 2.02f)
                lineToRelative(0.75f, 4.64f)
                lineToRelative(-6.17f, -1.31f)
                close()
            }
        }.build()
        return _Snowboarding!!
    }

@Suppress("ObjectPropertyName")
private var _Snowboarding: ImageVector? = null
