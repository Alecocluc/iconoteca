package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraOff20: ImageVector
    get() {
        if (_CameraOff20 != null) {
            return _CameraOff20!!
        }
        _CameraOff20 = ImageVector.Builder(
            name = "CameraOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 4.2f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.95f, -0.95f)
                curveToRelative(-0.22f, 0.07f, -0.46f, 0.1f, -0.7f, 0.1f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.02f, 0.62f, -1.9f, 1.5f, -2.3f)
                close()
                moveTo(15.3f, 16f)
                lineToRelative(-2.85f, -2.84f)
                arcToRelative(4f, 4f, 0f, false, true, -5.61f, -5.61f)
                lineTo(4.31f, 5f)
                curveToRelative(-0.74f, 0.1f, -1.3f, 0.73f, -1.3f, 1.49f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(10.78f)
                close()
                moveToRelative(-3.56f, -3.55f)
                lineTo(7.55f, 8.26f)
                arcToRelative(3f, 3f, 0f, false, false, 4.18f, 4.18f)
                close()
                moveToRelative(-3.3f, -6.13f)
                lineToRelative(0.78f, 0.78f)
                arcToRelative(3f, 3f, 0f, false, true, 3.68f, 3.68f)
                lineToRelative(0.78f, 0.78f)
                arcTo(3.99f, 3.99f, 0f, false, false, 10f, 6f)
                curveToRelative(-0.55f, 0f, -1.08f, 0.11f, -1.56f, 0.32f)
                close()
                moveTo(17f, 14.5f)
                curveToRelative(0f, 0.12f, 0f, 0.23f, -0.03f, 0.34f)
                lineToRelative(0.77f, 0.78f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-1.69f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.89f, 2f)
                horizontalLineTo(8.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(6.2f, 4f)
                horizontalLineToRelative(-0.07f)
                lineToRelative(0.79f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.07f)
                lineToRelative(0.73f, -1.44f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8.12f, 3f)
                horizontalLineToRelative(3.77f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(0.72f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.28f)
                horizontalLineToRelative(2f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _CameraOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOff20: ImageVector? = null
