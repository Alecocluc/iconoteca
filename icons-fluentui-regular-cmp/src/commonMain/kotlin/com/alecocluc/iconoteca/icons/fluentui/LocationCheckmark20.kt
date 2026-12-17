package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationCheckmark20: ImageVector
    get() {
        if (_LocationCheckmark20 != null) {
            return _LocationCheckmark20!!
        }
        _LocationCheckmark20 = ImageVector.Builder(
            name = "LocationCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.42f, 7.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.63f)
                lineTo(9f, 10.3f)
                lineTo(7.35f, 8.65f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.77f)
                lineToRelative(2f, 2f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.13f, 0.46f, 0.11f, 0.63f, -0.06f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.08f)
                close()
                moveToRelative(1.53f, -3.23f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 9.9f)
                lineToRelative(-1.13f, 1.12f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, 9.9f, -9.9f)
                close()
                moveToRelative(-0.7f, 0.7f)
                arcToRelative(6f, 6f, 0f, false, false, -8.67f, 8.32f)
                lineToRelative(0.17f, 0.18f)
                lineToRelative(0.58f, 0.57f)
                lineToRelative(2.98f, 2.9f)
                lineToRelative(0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, 0f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(2.22f, -2.17f)
                lineToRelative(1.32f, -1.3f)
                lineToRelative(0.18f, -0.18f)
                arcToRelative(6f, 6f, 0f, false, false, -0.18f, -8.31f)
                close()
            }
        }.build()
        return _LocationCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark20: ImageVector? = null
