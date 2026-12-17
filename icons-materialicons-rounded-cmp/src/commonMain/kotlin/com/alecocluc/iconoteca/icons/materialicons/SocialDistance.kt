package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SocialDistance: ImageVector
    get() {
        if (_SocialDistance != null) {
            return _SocialDistance!!
        }
        _SocialDistance = ImageVector.Builder(
            name = "SocialDistance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(4.78f, 3.58f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 2f, 10.43f)
                verticalLineTo(11f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                close()
                moveTo(18f, 7f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(2.78f, 1.58f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 14f, 10.43f)
                verticalLineTo(11f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                close()
                moveToRelative(0.87f, 8.07f)
                lineToRelative(-2.79f, -2.79f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.86f, 0.35f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.79f)
                curveToRelative(0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f)
                lineToRelative(-2.79f, 2.79f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, -0.36f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.79f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f)
                close()
            }
        }.build()
        return _SocialDistance!!
    }

@Suppress("ObjectPropertyName")
private var _SocialDistance: ImageVector? = null
