package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudOff20: ImageVector
    get() {
        if (_CloudOff20 != null) {
            return _CloudOff20!!
        }
        _CloudOff20 = ImageVector.Builder(
            name = "CloudOff20",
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
                lineToRelative(3.67f, 3.67f)
                curveToRelative(-0.25f, 0.53f, -0.4f, 1.11f, -0.47f, 1.73f)
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(9.01f)
                lineToRelative(2.86f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(13.3f, 14f)
                horizontalLineToRelative(-8f)
                arcTo(2.33f, 2.33f, 0f, false, true, 3f, 11.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 2.28f, -2.37f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.9f)
                curveToRelative(0.04f, -0.38f, 0.11f, -0.74f, 0.23f, -1.06f)
                lineTo(13.29f, 14f)
                close()
                moveTo(17f, 11.62f)
                curveToRelative(0f, 0.9f, -0.48f, 1.68f, -1.18f, 2.08f)
                lineToRelative(0.73f, 0.73f)
                arcToRelative(3.4f, 3.4f, 0f, false, false, 1.45f, -2.8f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.38f)
                horizontalLineToRelative(-0.07f)
                curveTo(14.4f, 5.92f, 12.82f, 4f, 10f, 4f)
                curveToRelative(-1.2f, 0f, -2.2f, 0.35f, -2.94f, 0.94f)
                lineToRelative(0.71f, 0.71f)
                arcTo(3.76f, 3.76f, 0f, false, true, 10f, 5f)
                curveToRelative(2.1f, 0f, 3.45f, 1.32f, 3.65f, 3.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.9f)
                horizontalLineToRelative(0.07f)
                arcTo(2.33f, 2.33f, 0f, false, true, 17f, 11.62f)
                close()
            }
        }.build()
        return _CloudOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff20: ImageVector? = null
