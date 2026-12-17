package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationDismiss20: ImageVector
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
                moveTo(14.95f, 13.96f)
                arcToRelative(7f, 7f, 0f, true, false, -9.9f, 0f)
                lineToRelative(1.52f, 1.5f)
                lineToRelative(2.04f, 1.98f)
                lineToRelative(0.14f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 2.64f, -0.12f)
                lineToRelative(2.43f, -2.37f)
                lineToRelative(1.13f, -1.12f)
                close()
                moveToRelative(-9.2f, -9.2f)
                arcToRelative(6f, 6f, 0f, false, true, 8.67f, 8.3f)
                lineToRelative(-0.18f, 0.19f)
                lineToRelative(-1.32f, 1.3f)
                lineToRelative(-2.23f, 2.17f)
                lineToRelative(-0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, 0f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-2.97f, -2.9f)
                lineToRelative(-0.58f, -0.57f)
                lineToRelative(-0.17f, -0.18f)
                arcToRelative(6f, 6f, 0f, false, true, 0.17f, -8.31f)
                close()
                moveToRelative(1.4f, 1.39f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(10f, 8.29f)
                lineToRelative(2.15f, -2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(10.71f, 9f)
                lineToRelative(2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 9.71f)
                lineToRelative(-2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(9.29f, 9f)
                lineTo(7.15f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _LocationDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationDismiss20: ImageVector? = null
