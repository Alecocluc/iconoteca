package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationOff16: ImageVector
    get() {
        if (_LocationOff16 != null) {
            return _LocationOff16!!
        }
        _LocationOff16 = ImageVector.Builder(
            name = "LocationOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2.66f, -2.65f)
                arcToRelative(24.3f, 24.3f, 0f, false, true, -2.33f, 2.36f)
                curveToRelative(-0.67f, 0.59f, -1.65f, 0.59f, -2.32f, 0f)
                curveTo(5.1f, 13.02f, 2f, 9.87f, 2f, 7f)
                curveToRelative(0f, -1.22f, 0.37f, -2.35f, 1f, -3.3f)
                lineTo(1.14f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(3.7f, 4.42f)
                arcTo(4.98f, 4.98f, 0f, false, false, 3f, 7f)
                curveToRelative(0f, 1.1f, 0.61f, 2.4f, 1.57f, 3.68f)
                arcToRelative(21.37f, 21.37f, 0f, false, false, 2.93f, 3.13f)
                curveToRelative(0.3f, 0.25f, 0.7f, 0.25f, 1f, 0f)
                curveToRelative(0.66f, -0.58f, 1.5f, -1.4f, 2.28f, -2.32f)
                lineToRelative(-2.3f, -2.3f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5.8f, 6.51f)
                lineTo(3.71f, 4.42f)
                close()
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                curveToRelative(0f, 1.2f, -0.54f, 2.44f, -1.29f, 3.59f)
                lineTo(12f, 9.86f)
                curveTo(12.6f, 8.86f, 13f, 7.87f, 13f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, -7.93f, -4.05f)
                lineToRelative(-0.71f, -0.72f)
                arcTo(5.97f, 5.97f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 3.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.05f, 3.18f)
                lineToRelative(-0.8f, -0.8f)
                verticalLineTo(7f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.37f, -1.24f)
                lineToRelative(-0.8f, -0.8f)
                curveToRelative(0.28f, -0.14f, 0.59f, -0.21f, 0.92f, -0.21f)
                close()
            }
        }.build()
        return _LocationOff16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff16: ImageVector? = null
