package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WheelchairAccess24: ImageVector
    get() {
        if (_WheelchairAccess24 != null) {
            return _WheelchairAccess24!!
        }
        _WheelchairAccess24 = ImageVector.Builder(
            name = "WheelchairAccess24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(1.3f, -6.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.76f, -0.1f)
                lineToRelative(3.61f, 2.31f)
                lineToRelative(1.15f, 0.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.33f, 2.25f)
                lineTo(14.53f, 12f)
                horizontalLineTo(19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.48f, 1.75f)
                lineToRelative(-1f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.96f, -0.5f)
                lineToRelative(0.71f, -4.25f)
                horizontalLineToRelative(-1.9f)
                arcToRelative(7f, 7f, 0f, false, false, -4.65f, -5.15f)
                lineToRelative(1.44f, -1.7f)
                lineToRelative(-1.18f, -0.74f)
                lineToRelative(-1.02f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -2.15f)
                lineTo(9.7f, 4.43f)
                lineToRelative(0.1f, -0.09f)
                close()
                moveTo(18.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _WheelchairAccess24!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairAccess24: ImageVector? = null
