package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationOff20: ImageVector
    get() {
        if (_LocationOff20 != null) {
            return _LocationOff20!!
        }
        _LocationOff20 = ImageVector.Builder(
            name = "LocationOff20",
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
                lineToRelative(-3.06f, -3.05f)
                lineToRelative(-0.27f, 0.27f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.13f, -0.12f)
                lineToRelative(-2.05f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, -0.78f, -8.97f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4.99f, 5.7f)
                arcToRelative(6f, 6f, 0f, false, false, 0.59f, 7.37f)
                lineToRelative(0.18f, 0.18f)
                lineToRelative(0.57f, 0.57f)
                lineToRelative(2.98f, 2.9f)
                lineToRelative(0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, 0f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(2.22f, -2.17f)
                lineToRelative(0.47f, -0.46f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.5f, -3.5f)
                lineTo(5f, 5.7f)
                close()
                moveToRelative(0.65f, -2.18f)
                arcToRelative(7f, 7f, 0f, false, true, 9.84f, 9.84f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(6f, 6f, 0f, false, false, -8.42f, -8.42f)
                lineToRelative(-0.7f, -0.7f)
                close()
                moveTo(8.25f, 9f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-1.79f, -1.8f)
                verticalLineTo(9f)
                close()
                moveTo(10f, 6.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.42f, 4.05f)
                lineToRelative(-0.76f, -0.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.2f, -2.2f)
                lineToRelative(-0.76f, -0.76f)
                curveToRelative(0.39f, -0.21f, 0.83f, -0.33f, 1.3f, -0.33f)
                close()
            }
        }.build()
        return _LocationOff20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff20: ImageVector? = null
