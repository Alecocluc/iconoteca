package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraOff20: ImageVector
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
                moveToRelative(8.95f, 8.96f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -4.18f, -4.18f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(4f, 4f, 0f, false, false, 5.61f, 5.61f)
                close()
                moveTo(9.22f, 7.1f)
                lineToRelative(3.68f, 3.68f)
                arcTo(3f, 3f, 0f, false, false, 9.22f, 7.1f)
                close()
                moveTo(14f, 10f)
                curveToRelative(0f, 0.55f, -0.11f, 1.08f, -0.32f, 1.56f)
                lineToRelative(4.06f, 4.06f)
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
                lineToRelative(2.32f, 2.32f)
                arcTo(3.99f, 3.99f, 0f, false, true, 14f, 10f)
                close()
            }
        }.build()
        return _CameraOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOff20: ImageVector? = null
