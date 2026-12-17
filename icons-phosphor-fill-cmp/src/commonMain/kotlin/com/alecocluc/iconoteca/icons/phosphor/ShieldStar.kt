package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShieldStar: ImageVector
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
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.62f, 75.82f, 119.34f, 91f, 124.38f)
                arcToRelative(15.44f, 15.44f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.77f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(-37f, 87.43f)
                lineToRelative(-30.31f, 12.12f)
                lineTo(158.4f, 163.2f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, 9.6f)
                lineTo(128f, 149.33f)
                lineTo(110.4f, 172.8f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, -9.6f)
                lineToRelative(17.74f, -23.65f)
                lineTo(85f, 127.43f)
                arcTo(8f, 8f, 0f, true, true, 91f, 112.57f)
                lineToRelative(29f, 11.61f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(28.18f)
                lineToRelative(29f, -11.61f)
                arcTo(8f, 8f, 0f, true, true, 171f, 127.43f)
                close()
            }
        }.build()
        return _ShieldStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldStar: ImageVector? = null
