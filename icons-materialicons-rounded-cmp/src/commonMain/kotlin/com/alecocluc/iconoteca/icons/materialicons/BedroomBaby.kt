package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BedroomBaby: ImageVector
    get() {
        if (_BedroomBaby != null) {
            return _BedroomBaby!!
        }
        _BedroomBaby = ImageVector.Builder(
            name = "BedroomBaby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8f, 15.99f)
                arcToRelative(9.83f, 9.83f, 0f, false, true, -6.4f, -2.35f)
                arcToRelative(0.762f, 0.762f, 0f, false, true, -0.04f, -1.11f)
                curveToRelative(0.27f, -0.27f, 0.71f, -0.29f, 1.01f, -0.04f)
                curveToRelative(0.19f, 0.16f, 0.39f, 0.31f, 0.6f, 0.46f)
                lineTo(8f, 13.49f)
                verticalLineTo(9.5f)
                lineToRelative(-1f, 0.65f)
                curveToRelative(-0.32f, 0.21f, -0.73f, 0.16f, -0.99f, -0.12f)
                lineTo(6f, 10.01f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.03f, -1.08f)
                curveToRelative(0.3f, -0.33f, 0.65f, -0.74f, 0.86f, -0.98f)
                curveToRelative(0.09f, -0.11f, 0.07f, -0.28f, -0.04f, -0.36f)
                curveToRelative(0f, 0f, -0.81f, -0.31f, -0.79f, -0.57f)
                curveToRelative(0f, -0.11f, 3.36f, -0.03f, 3.36f, -0.03f)
                curveToRelative(0.18f, 0f, 0.34f, 0.1f, 0.43f, 0.25f)
                lineToRelative(1.44f, 2.5f)
                curveToRelative(0.09f, 0.15f, 0.25f, 0.25f, 0.43f, 0.25f)
                horizontalLineToRelative(4.83f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(2.5f)
                lineToRelative(0.84f, 1.46f)
                curveToRelative(0.2f, -0.15f, 0.4f, -0.3f, 0.6f, -0.46f)
                curveToRelative(0.3f, -0.25f, 0.73f, -0.23f, 1.01f, 0.04f)
                curveToRelative(0.31f, 0.31f, 0.29f, 0.82f, -0.04f, 1.11f)
                arcTo(9.875f, 9.875f, 0f, false, true, 12f, 17.99f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.69f, 14.24f)
                arcToRelative(7.72f, 7.72f, 0f, false, true, -5.4f, 0f)
                lineToRelative(-0.81f, 1.41f)
                lineToRelative(-0.03f, 0.06f)
                curveToRelative(1.1f, 0.52f, 2.28f, 0.79f, 3.53f, 0.79f)
                reflectiveCurveToRelative(2.45f, -0.28f, 3.55f, -0.79f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.81f, -1.41f)
                close()
            }
        }.build()
        return _BedroomBaby!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomBaby: ImageVector? = null
