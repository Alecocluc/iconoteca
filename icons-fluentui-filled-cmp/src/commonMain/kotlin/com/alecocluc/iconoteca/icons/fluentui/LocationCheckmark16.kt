package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationCheckmark16: ImageVector
    get() {
        if (_LocationCheckmark16 != null) {
            return _LocationCheckmark16!!
        }
        _LocationCheckmark16 = ImageVector.Builder(
            name = "LocationCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                curveToRelative(0f, 2.88f, -3.1f, 6.01f, -4.84f, 7.54f)
                curveToRelative(-0.67f, 0.6f, -1.65f, 0.6f, -2.32f, 0f)
                curveTo(5.1f, 13.01f, 2f, 9.88f, 2f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                close()
                moveToRelative(-3.88f, -1.84f)
                lineTo(7.25f, 8.04f)
                lineToRelative(-1.4f, -1.4f)
                lineToRelative(-0.07f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.76f)
                lineTo(6.9f, 9.1f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.14f, 0.46f, 0.12f, 0.63f, -0.06f)
                lineToRelative(3.23f, -3.23f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.64f)
                close()
            }
        }.build()
        return _LocationCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark16: ImageVector? = null
