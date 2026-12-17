package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff20: ImageVector
    get() {
        if (_PersonCircleOff20 != null) {
            return _PersonCircleOff20!!
        }
        _PersonCircleOff20 = ImageVector.Builder(
            name = "PersonCircleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.29f, 16f)
                arcTo(8f, 8f, 0f, false, true, 4f, 4.7f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(7.5f, 10f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.62f)
                curveToRelative(0.74f, 0.59f, 1.74f, 0.88f, 2.79f, 0.88f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.88f)
                lineToRelative(0.32f, -0.3f)
                lineTo(9.29f, 10f)
                horizontalLineTo(7.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 6.62f, 12.5f)
                lineToRelative(-2.64f, -2.64f)
                lineToRelative(0.02f, -0.36f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-0.38f)
                lineTo(10.9f, 8.78f)
                arcTo(2f, 2f, 0f, true, false, 8.22f, 6.1f)
                lineTo(5.5f, 3.38f)
                arcTo(7.96f, 7.96f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _PersonCircleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff20: ImageVector? = null
