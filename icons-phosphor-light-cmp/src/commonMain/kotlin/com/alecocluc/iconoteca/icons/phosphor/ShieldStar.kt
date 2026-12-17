package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldStar: ImageVector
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
            ) {
                moveTo(173.57f, 117.77f)
                arcToRelative(6f, 6f, 0f, false, true, -3.34f, 7.8f)
                lineTo(137.5f, 138.66f)
                lineToRelative(19.3f, 25.74f)
                arcToRelative(6f, 6f, 0f, false, true, -9.6f, 7.2f)
                lineTo(128f, 146f)
                lineToRelative(-19.2f, 25.6f)
                arcToRelative(6f, 6f, 0f, true, true, -9.6f, -7.2f)
                lineToRelative(19.3f, -25.74f)
                lineTo(85.77f, 125.57f)
                arcToRelative(6f, 6f, 0f, false, true, 4.46f, -11.14f)
                lineTo(122f, 127.14f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(31.14f)
                lineToRelative(31.77f, -12.71f)
                arcTo(6f, 6f, 0f, false, true, 173.57f, 117.77f)
                close()
                moveTo(222f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 88.25f, -74.68f, 117.52f, -89.65f, 122.49f)
                arcToRelative(13.5f, 13.5f, 0f, false, true, -8.7f, 0f)
                curveTo(108.68f, 232.31f, 34f, 203f, 34f, 114.79f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 48f, 42f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 80f, 67.84f, 106.59f, 81.43f, 111.1f)
                arcToRelative(1.57f, 1.57f, 0f, false, false, 1.13f, 0f)
                curveToRelative(13.6f, -4.51f, 81.44f, -31.09f, 81.44f, -111.1f)
                close()
            }
        }.build()
        return _ShieldStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldStar: ImageVector? = null
