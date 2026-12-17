package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.DeviceFloppy: ImageVector
    get() {
        if (_DeviceFloppy != null) {
            return _DeviceFloppy!!
        }
        _DeviceFloppy = ImageVector.Builder(
            name = "DeviceFloppy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.707f, 0.293f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.293f, 0.707f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-12f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.883f, 0.993f)
                lineToRelative(0.117f, 0.007f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-4f, 8f)
                arcToRelative(2.995f, 2.995f, 0f, false, false, -2.995f, 2.898f)
                arcToRelative(1f, 1f, 0f, false, false, -0.005f, 0.102f)
                arcToRelative(3f, 3f, 0f, true, false, 3f, -3f)
                moveToRelative(1f, -8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _DeviceFloppy!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceFloppy: ImageVector? = null
