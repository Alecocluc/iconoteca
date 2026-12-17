package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationDismiss20: ImageVector
    get() {
        if (_LocationDismiss20 != null) {
            return _LocationDismiss20!!
        }
        _LocationDismiss20 = ImageVector.Builder(
            name = "LocationDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.95f, 4.05f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 9.9f)
                lineToRelative(-1.13f, 1.12f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, 9.9f, -9.9f)
                close()
                moveToRelative(-7.8f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(9.29f, 9f)
                lineToRelative(-2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(10f, 9.71f)
                lineToRelative(2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 9f)
                lineToRelative(2.14f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 8.29f)
                lineTo(7.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _LocationDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationDismiss20: ImageVector? = null
