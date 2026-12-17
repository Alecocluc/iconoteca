package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TravelExplore: ImageVector
    get() {
        if (_TravelExplore != null) {
            return _TravelExplore!!
        }
        _TravelExplore = ImageVector.Builder(
            name = "TravelExplore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.3f, 16.9f)
                curveToRelative(0.58f, -1.01f, 0.95f, -2.23f, 0.51f, -3.65f)
                curveToRelative(-0.53f, -1.72f, -2.04f, -3.05f, -3.84f, -3.22f)
                arcToRelative(4.498f, 4.498f, 0f, false, false, -4.95f, 4.95f)
                curveToRelative(0.18f, 1.79f, 1.5f, 3.31f, 3.22f, 3.84f)
                curveToRelative(1.43f, 0.44f, 2.64f, 0.07f, 3.65f, -0.51f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                lineTo(19.3f, 16.9f)
                close()
                moveToRelative(-3.8f, 0.1f)
                curveToRelative(-1.4f, 0f, -2.5f, -1.1f, -2.5f, -2.5f)
                reflectiveCurveToRelative(1.1f, -2.5f, 2.5f, -2.5f)
                reflectiveCurveToRelative(2.5f, 1.1f, 2.5f, 2.5f)
                reflectiveCurveToRelative(-1.1f, 2.5f, -2.5f, 2.5f)
                close()
                moveTo(12f, 20f)
                verticalLineToRelative(2f)
                curveTo(6.48f, 22f, 2f, 17.52f, 2f, 12f)
                reflectiveCurveTo(6.48f, 2f, 12f, 2f)
                curveToRelative(4.84f, 0f, 8.87f, 3.44f, 9.8f, 8f)
                horizontalLineToRelative(-2.07f)
                arcTo(8f, 8f, 0f, false, false, 15f, 4.59f)
                verticalLineTo(5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineTo(9f)
                lineToRelative(-4.79f, -4.79f)
                curveTo(4.08f, 10.79f, 4f, 11.38f, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                close()
            }
        }.build()
        return _TravelExplore!!
    }

@Suppress("ObjectPropertyName")
private var _TravelExplore: ImageVector? = null
