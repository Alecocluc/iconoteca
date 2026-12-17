package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationRipple12: ImageVector
    get() {
        if (_LocationRipple12 != null) {
            return _LocationRipple12!!
        }
        _LocationRipple12 = ImageVector.Builder(
            name = "LocationRipple12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                curveToRelative(0f, 0.45f, 0.26f, 1.04f, 0.7f, 1.67f)
                curveToRelative(0.41f, 0.62f, 0.94f, 1.2f, 1.38f, 1.65f)
                curveToRelative(0.24f, 0.24f, 0.6f, 0.24f, 0.84f, 0f)
                curveToRelative(0.44f, -0.44f, 0.97f, -1.03f, 1.39f, -1.65f)
                curveToRelative(0.43f, -0.63f, 0.69f, -1.22f, 0.69f, -1.67f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 2f)
                close()
                moveTo(2.5f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                curveToRelative(0f, 0.77f, -0.4f, 1.57f, -0.87f, 2.24f)
                arcToRelative(13.2f, 13.2f, 0f, false, true, -1.5f, 1.78f)
                curveToRelative(-0.63f, 0.63f, -1.63f, 0.63f, -2.26f, 0f)
                arcToRelative(13.2f, 13.2f, 0f, false, true, -1.5f, -1.78f)
                arcTo(4.24f, 4.24f, 0f, false, true, 2.5f, 4.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(2.42f, 8.06f)
                curveToRelative(0.12f, -0.12f, 0.27f, -0.23f, 0.43f, -0.33f)
                curveToRelative(0.2f, 0.28f, 0.43f, 0.54f, 0.64f, 0.78f)
                curveToRelative(-0.16f, 0.09f, -0.28f, 0.17f, -0.36f, 0.26f)
                curveToRelative(-0.11f, 0.11f, -0.13f, 0.2f, -0.13f, 0.23f)
                curveToRelative(0f, 0.04f, 0.02f, 0.12f, 0.13f, 0.23f)
                curveToRelative(0.12f, 0.12f, 0.31f, 0.25f, 0.6f, 0.37f)
                arcTo(6f, 6f, 0f, false, false, 6f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 2.28f, -0.4f)
                curveToRelative(0.28f, -0.12f, 0.47f, -0.25f, 0.59f, -0.37f)
                curveToRelative(0.11f, -0.11f, 0.13f, -0.2f, 0.13f, -0.23f)
                curveToRelative(0f, -0.04f, -0.02f, -0.12f, -0.13f, -0.23f)
                curveToRelative(-0.08f, -0.09f, -0.2f, -0.17f, -0.36f, -0.26f)
                curveToRelative(0.21f, -0.24f, 0.43f, -0.5f, 0.64f, -0.78f)
                curveToRelative(0.16f, 0.1f, 0.3f, 0.21f, 0.43f, 0.33f)
                curveToRelative(0.24f, 0.25f, 0.42f, 0.56f, 0.42f, 0.94f)
                curveToRelative(0f, 0.38f, -0.18f, 0.7f, -0.42f, 0.94f)
                reflectiveCurveToRelative(-0.55f, 0.43f, -0.9f, 0.58f)
                curveToRelative(-0.72f, 0.3f, -1.66f, 0.48f, -2.68f, 0.48f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, -2.67f, -0.48f)
                arcToRelative(2.85f, 2.85f, 0f, false, true, -0.91f, -0.58f)
                arcTo(1.33f, 1.33f, 0f, false, true, 2f, 9f)
                curveToRelative(0f, -0.38f, 0.18f, -0.7f, 0.42f, -0.94f)
                close()
            }
        }.build()
        return _LocationRipple12!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple12: ImageVector? = null
