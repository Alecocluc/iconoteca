package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SocialDistance: ImageVector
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
                moveToRelative(-2.77f, 4.43f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(18.17f, 16f)
                horizontalLineTo(5.83f)
                lineToRelative(1.58f, -1.59f)
                lineTo(6f, 13f)
                lineToRelative(-4f, 4f)
                lineToRelative(3.99f, 3.99f)
                lineToRelative(1.41f, -1.41f)
                lineTo(5.83f, 18f)
                horizontalLineToRelative(12.34f)
                lineToRelative(-1.58f, 1.58f)
                lineTo(18f, 20.99f)
                lineTo(22f, 17f)
                lineToRelative(-3.99f, -3.99f)
                close()
            }
        }.build()
        return _SocialDistance!!
    }

@Suppress("ObjectPropertyName")
private var _SocialDistance: ImageVector? = null
