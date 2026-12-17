package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.DeviceGamepad2: ImageVector
    get() {
        if (_DeviceGamepad2 != null) {
            return _DeviceGamepad2!!
        }
        _DeviceGamepad2 = ImageVector.Builder(
            name = "DeviceGamepad2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, 5.945f, 5.187f)
                lineToRelative(1.532f, 7.883f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, -5.632f, 2.903f)
                lineToRelative(-3.776f, -3.974f)
                lineToRelative(-3.14f, 0.001f)
                lineToRelative(-3.719f, 3.916f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, -5.629f, -2.92f)
                lineToRelative(1.634f, -8.173f)
                arcToRelative(6f, 6f, 0f, false, true, 5.885f, -4.823f)
                close()
                moveToRelative(-7.5f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                moveToRelative(10f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
            }
        }.build()
        return _DeviceGamepad2!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceGamepad2: ImageVector? = null
