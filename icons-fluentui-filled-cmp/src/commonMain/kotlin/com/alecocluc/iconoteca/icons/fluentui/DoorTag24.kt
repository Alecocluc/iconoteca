package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoorTag24: ImageVector
    get() {
        if (_DoorTag24 != null) {
            return _DoorTag24!!
        }
        _DoorTag24 = ImageVector.Builder(
            name = "DoorTag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                curveToRelative(-0.49f, 0f, -0.92f, 0.23f, -1.2f, 0.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.6f, -2.7f)
                arcTo(6f, 6f, 0f, false, true, 18f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-2.25f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _DoorTag24!!
    }

@Suppress("ObjectPropertyName")
private var _DoorTag24: ImageVector? = null
