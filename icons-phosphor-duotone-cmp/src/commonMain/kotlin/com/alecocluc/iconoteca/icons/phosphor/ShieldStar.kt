package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldStar: ImageVector
    get() {
        if (_ShieldStar != null) {
            return _ShieldStar!!
        }
        _ShieldStar = ImageVector.Builder(
            name = "ShieldStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 84.18f, -71.31f, 112.07f, -85.54f, 116.8f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -4.92f, 0f)
                curveTo(111.31f, 226.86f, 40f, 199f, 40f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80.57f, 117f)
                arcTo(8f, 8f, 0f, false, true, 91f, 112.57f)
                lineToRelative(29f, 11.61f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(28.18f)
                lineToRelative(29f, -11.61f)
                arcTo(8f, 8f, 0f, true, true, 171f, 127.43f)
                lineToRelative(-30.31f, 12.12f)
                lineTo(158.4f, 163.2f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, 9.6f)
                lineTo(128f, 149.33f)
                lineTo(110.4f, 172.8f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, -9.6f)
                lineToRelative(17.74f, -23.65f)
                lineTo(85f, 127.43f)
                arcTo(8f, 8f, 0f, false, true, 80.57f, 117f)
                close()
                moveTo(224f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.62f, -75.82f, 119.34f, -91f, 124.39f)
                arcToRelative(15.44f, 15.44f, 0f, false, true, -10f, 0f)
                curveToRelative(-15.2f, -5f, -91f, -34.76f, -91f, -124.38f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 48f, 40f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 56f)
                close()
                moveToRelative(-16f, 0f)
                lineTo(48f, 56f)
                verticalLineToRelative(58.79f)
                curveToRelative(0f, 78.5f, 66.47f, 104.68f, 80f, 109.18f)
                curveToRelative(13.66f, -4.56f, 80f, -30.76f, 80f, -109.18f)
                close()
            }
        }.build()
        return _ShieldStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldStar: ImageVector? = null
