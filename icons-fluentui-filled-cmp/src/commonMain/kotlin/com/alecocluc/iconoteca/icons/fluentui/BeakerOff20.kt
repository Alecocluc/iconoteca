package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerOff20: ImageVector
    get() {
        if (_BeakerOff20 != null) {
            return _BeakerOff20!!
        }
        _BeakerOff20 = ImageVector.Builder(
            name = "BeakerOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.99f, 7.7f)
                verticalLineToRelative(0.99f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.41f, 1.66f)
                lineTo(5.68f, 12f)
                horizontalLineToRelative(5.61f)
                lineToRelative(1f, 1f)
                horizontalLineTo(5.15f)
                lineToRelative(-0.97f, 1.79f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                curveToRelative(0.5f, 0f, 0.93f, -0.24f, 1.2f, -0.6f)
                lineToRelative(1.45f, 1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(7f, 4.87f)
                lineTo(14.12f, 12f)
                horizontalLineToRelative(0.2f)
                lineToRelative(-0.9f, -1.66f)
                arcTo(3.5f, 3.5f, 0f, false, true, 13f, 8.68f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.4f)
                lineToRelative(0.61f, 0.6f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.87f)
                close()
            }
        }.build()
        return _BeakerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerOff20: ImageVector? = null
