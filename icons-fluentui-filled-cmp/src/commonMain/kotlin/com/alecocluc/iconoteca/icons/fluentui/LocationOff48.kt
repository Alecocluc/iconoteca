package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationOff48: ImageVector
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
                moveTo(24f, 4f)
                arcToRelative(17f, 17f, 0f, false, true, 12.98f, 27.98f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                lineToRelative(-0.2f, 0.2f)
                lineToRelative(-7.83f, -7.83f)
                arcToRelative(6f, 6f, 0f, false, false, -8.33f, -8.34f)
                lineTo(12.8f, 8.21f)
                curveTo(15.8f, 5.59f, 19.71f, 4f, 24f, 4f)
                close()
                moveToRelative(-5.9f, 15.88f)
                arcTo(6.02f, 6.02f, 0f, false, false, 24f, 27f)
                curveToRelative(0.38f, 0f, 0.76f, -0.04f, 1.12f, -0.1f)
                lineToRelative(-7.01f, -7.02f)
                close()
            }
        }.build()
        return _LocationOff48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff48: ImageVector? = null
