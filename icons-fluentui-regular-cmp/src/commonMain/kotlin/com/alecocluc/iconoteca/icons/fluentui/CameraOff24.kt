package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraOff24: ImageVector
    get() {
        if (_CameraOff24 != null) {
            return _CameraOff24!!
        }
        _CameraOff24 = ImageVector.Builder(
            name = "CameraOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(4.14f, 5.2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.36f, 0f, 0.7f, -0.06f, 1.02f, -0.16f)
                lineToRelative(0.95f, 0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(18.44f, 19.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(0.19f)
                lineToRelative(3.11f, 3.11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.34f, 6.34f)
                lineToRelative(3.55f, 3.55f)
                close()
                moveToRelative(-8.82f, -8.82f)
                lineToRelative(4.2f, 4.2f)
                arcToRelative(3f, 3f, 0f, false, true, -4.2f, -4.2f)
                close()
                moveToRelative(1.62f, -2.62f)
                lineTo(12.8f, 9.6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.1f, 2.11f)
                lineToRelative(1.55f, 1.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -5.2f, -5.2f)
                close()
                moveToRelative(9.26f, 0.19f)
                verticalLineToRelative(9.07f)
                lineToRelative(1.36f, 1.36f)
                curveToRelative(0.1f, -0.3f, 0.14f, -0.6f, 0.14f, -0.93f)
                verticalLineToRelative(-9.5f)
                curveTo(22f, 6.45f, 20.54f, 5f, 18.75f, 5f)
                horizontalLineToRelative(-2.07f)
                lineToRelative(-0.82f, -1.39f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.94f, -1.1f)
                horizontalLineToRelative(-3.8f)
                curveToRelative(-0.78f, 0f, -1.5f, 0.4f, -1.91f, 1.07f)
                lineToRelative(-0.56f, 0.9f)
                lineToRelative(1.1f, 1.08f)
                lineToRelative(0.73f, -1.2f)
                lineToRelative(0.07f, -0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.57f, -0.27f)
                horizontalLineToRelative(3.8f)
                curveToRelative(0.27f, 0f, 0.52f, 0.14f, 0.65f, 0.37f)
                lineToRelative(1.03f, 1.76f)
                curveToRelative(0.14f, 0.23f, 0.38f, 0.37f, 0.65f, 0.37f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
            }
        }.build()
        return _CameraOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOff24: ImageVector? = null
