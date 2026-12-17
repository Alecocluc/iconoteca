package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudOff20: ImageVector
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
                horizontalLineToRelative(-0.07f)
                arcTo(3.33f, 3.33f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(9.01f)
                lineToRelative(2.86f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(18f, 11.62f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, -1.45f, 2.8f)
                lineToRelative(-9.5f, -9.48f)
                arcTo(4.66f, 4.66f, 0f, false, true, 10f, 4f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 11.62f)
                close()
            }
        }.build()
        return _CloudOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff20: ImageVector? = null
