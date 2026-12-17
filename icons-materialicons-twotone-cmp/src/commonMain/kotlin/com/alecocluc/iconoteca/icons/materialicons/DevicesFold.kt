package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DevicesFold: ImageVector
    get() {
        if (_DevicesFold != null) {
            return _DevicesFold!!
        }
        _DevicesFold = ImageVector.Builder(
            name = "DevicesFold",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(15f, 3f)
                lineToRelative(-3f, 1.29f)
                verticalLineToRelative(13.68f)
                lineToRelative(3f, -1.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineToRelative(-3f)
                curveToRelative(0f, -1.44f, -1.47f, -2.4f, -2.79f, -1.84f)
                lineToRelative(-3f, 1.29f)
                curveTo(10.48f, 2.76f, 10f, 3.49f, 10f, 4.29f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8f, 1.29f)
                lineTo(15f, 3f)
                verticalLineToRelative(13.68f)
                lineToRelative(-3f, 1.29f)
                verticalLineTo(4.29f)
                close()
                moveTo(20f, 19f)
                horizontalLineToRelative(-5.33f)
                lineToRelative(1.12f, -0.48f)
                curveToRelative(0.73f, -0.32f, 1.21f, -1.04f, 1.21f, -1.84f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                close()
                moveTo(2f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _DevicesFold!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesFold: ImageVector? = null
