package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationCheckmark16: ImageVector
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
                moveTo(10.12f, 5.16f)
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
                moveToRelative(-0.96f, 9.4f)
                curveTo(10.9f, 13.02f, 14f, 9.87f, 14f, 7f)
                arcTo(6f, 6f, 0f, false, false, 2f, 7f)
                curveToRelative(0f, 2.87f, 3.1f, 6.02f, 4.84f, 7.56f)
                curveToRelative(0.67f, 0.59f, 1.65f, 0.59f, 2.32f, 0f)
                close()
                moveTo(8f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                curveToRelative(0f, 1.1f, -0.61f, 2.4f, -1.57f, 3.68f)
                arcToRelative(21.38f, 21.38f, 0f, false, true, -2.93f, 3.13f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -1f, 0f)
                curveToRelative(-0.84f, -0.75f, -2f, -1.87f, -2.93f, -3.13f)
                curveTo(3.61f, 9.4f, 3f, 8.11f, 3f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
            }
        }.build()
        return _LocationCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark16: ImageVector? = null
