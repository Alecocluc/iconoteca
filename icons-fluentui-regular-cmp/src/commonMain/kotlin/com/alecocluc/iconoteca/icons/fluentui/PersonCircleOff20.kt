package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff20: ImageVector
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
                moveTo(4.7f, 5.42f)
                arcToRelative(7f, 7f, 0f, false, false, 9.87f, 9.87f)
                lineToRelative(-1.47f, -1.47f)
                lineToRelative(-0.32f, 0.3f)
                curveToRelative(-0.74f, 0.59f, -1.74f, 0.88f, -2.79f, 0.88f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.79f, -0.88f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 11.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1.8f)
                lineTo(4.7f, 5.42f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 6.62f, 12.5f)
                lineToRelative(-0.73f, -0.73f)
                arcTo(7f, 7f, 0f, false, false, 6.22f, 4.1f)
                lineToRelative(-0.72f, -0.72f)
                arcTo(7.96f, 7.96f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(2.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.36f)
                lineTo(12.12f, 10f)
                horizontalLineToRelative(0.38f)
                close()
                moveTo(10f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, 3.78f)
                lineTo(8.22f, 6.1f)
                arcTo(2f, 2f, 0f, false, true, 10f, 5f)
                close()
            }
        }.build()
        return _PersonCircleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff20: ImageVector? = null
