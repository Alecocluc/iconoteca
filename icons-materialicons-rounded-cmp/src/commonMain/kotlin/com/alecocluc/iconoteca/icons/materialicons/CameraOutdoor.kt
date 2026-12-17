package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CameraOutdoor: ImageVector
    get() {
        if (_CameraOutdoor != null) {
            return _CameraOutdoor!!
        }
        _CameraOutdoor = ImageVector.Builder(
            name = "CameraOutdoor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                lineToRelative(1.27f, 0.67f)
                curveToRelative(0.33f, 0.18f, 0.73f, -0.06f, 0.73f, -0.44f)
                verticalLineToRelative(-2.46f)
                curveToRelative(0f, -0.38f, -0.4f, -0.62f, -0.73f, -0.44f)
                lineTo(18f, 14f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-7.2f, -9.1f)
                lineToRelative(-6f, 4.5f)
                curveToRelative(-0.5f, 0.38f, -0.8f, 0.97f, -0.8f, 1.6f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.63f, -0.3f, -1.22f, -0.8f, -1.6f)
                lineToRelative(-6f, -4.5f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, -2.4f, 0f)
                close()
            }
        }.build()
        return _CameraOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOutdoor: ImageVector? = null
