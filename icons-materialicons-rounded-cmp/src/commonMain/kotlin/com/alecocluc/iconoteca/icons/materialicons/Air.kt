package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Air: ImageVector
    get() {
        if (_Air != null) {
            return _Air!!
        }
        _Air = ImageVector.Builder(
            name = "Air",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.35f, 17.95f)
                curveToRelative(-0.28f, 0.89f, -1.01f, 1.62f, -1.9f, 1.9f)
                curveToRelative(-1.51f, 0.48f, -2.94f, -0.23f, -3.59f, -1.42f)
                curveToRelative(-0.35f, -0.65f, 0.17f, -1.43f, 0.91f, -1.43f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.34f, 0f, 0.68f, 0.16f, 0.84f, 0.46f)
                curveToRelative(0.17f, 0.32f, 0.5f, 0.54f, 0.89f, 0.54f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.96f, 0f, 3.5f, 1.9f, 2.85f, 3.95f)
                close()
                moveToRelative(4.56f, -12.28f)
                arcToRelative(3.492f, 3.492f, 0f, false, false, -2.58f, -2.58f)
                curveToRelative(-1.76f, -0.4f, -3.37f, 0.53f, -4.02f, 1.98f)
                curveToRelative(-0.31f, 0.67f, 0.17f, 1.43f, 0.9f, 1.43f)
                curveToRelative(0.39f, 0f, 0.75f, -0.22f, 0.9f, -0.57f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15.5f, 5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(16.33f, 8f, 15.5f, 8f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(12.5f)
                curveToRelative(2.2f, 0f, 3.93f, -2.04f, 3.41f, -4.33f)
                close()
                moveTo(18.4f, 11f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.93f, 1.39f)
                curveToRelative(-0.36f, 0.15f, -0.57f, 0.51f, -0.57f, 0.9f)
                curveToRelative(0f, 0.73f, 0.76f, 1.21f, 1.43f, 0.91f)
                arcToRelative(3.51f, 3.51f, 0f, false, false, 2f, -3.93f)
                curveTo(21.59f, 12.13f, 20.07f, 11f, 18.4f, 11f)
                close()
            }
        }.build()
        return _Air!!
    }

@Suppress("ObjectPropertyName")
private var _Air: ImageVector? = null
