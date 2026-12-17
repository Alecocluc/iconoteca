package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationOff48: ImageVector
    get() {
        if (_LocationOff48 != null) {
            return _LocationOff48!!
        }
        _LocationOff48 = ImageVector.Builder(
            name = "LocationOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.37f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(37.5f, 37.5f)
                lineToRelative(0.09f, 0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.75f)
                lineToRelative(-0.1f, -0.09f)
                lineToRelative(-8.14f, -8.15f)
                lineToRelative(-6.8f, 7.23f)
                arcToRelative(4f, 4f, 0f, false, true, -5.83f, 0f)
                lineTo(11f, 32f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(-0.02f, -0.02f)
                arcTo(17.05f, 17.05f, 0f, false, true, 7f, 21f)
                curveToRelative(0f, -3.48f, 1.04f, -6.7f, 2.83f, -9.4f)
                lineTo(4.37f, 6.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveToRelative(7.27f, 9.04f)
                arcToRelative(14.43f, 14.43f, 0f, false, false, 1.3f, 16.97f)
                lineToRelative(0.31f, 0.36f)
                lineTo(22.91f, 41f)
                curveToRelative(0.59f, 0.62f, 1.59f, 0.62f, 2.18f, 0f)
                lineToRelative(6.86f, -7.28f)
                lineToRelative(-6f, -6f)
                arcToRelative(7f, 7f, 0f, false, true, -8.67f, -8.67f)
                lineToRelative(-5.64f, -5.64f)
                close()
                moveTo(24f, 4f)
                arcToRelative(17f, 17f, 0f, false, true, 13f, 27.96f)
                lineToRelative(-0.02f, 0.02f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                lineToRelative(-0.2f, 0.2f)
                lineToRelative(-1.78f, -1.78f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -20.48f, -20.4f)
                lineTo(12.8f, 8.21f)
                curveTo(15.8f, 5.59f, 19.71f, 4f, 24f, 4f)
                close()
                moveToRelative(0f, 10f)
                arcToRelative(7f, 7f, 0f, false, true, 5.68f, 11.09f)
                lineToRelative(-1.8f, -1.81f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.16f, -6.16f)
                lineToRelative(-1.8f, -1.8f)
                arcTo(6.97f, 6.97f, 0f, false, true, 24f, 14f)
                close()
            }
        }.build()
        return _LocationOff48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff48: ImageVector? = null
