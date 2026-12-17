package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Help: ImageVector
    get() {
        if (_Help != null) {
            return _Help!!
        }
        _Help = ImageVector.Builder(
            name = "Help",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3.34f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 17.32f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -17.32f)
                moveToRelative(-5f, 12.66f)
                arcToRelative(1f, 1f, 0f, false, false, -0.993f, 0.883f)
                lineToRelative(-0.007f, 0.127f)
                arcToRelative(1f, 1f, 0f, false, false, 1.993f, 0.117f)
                lineToRelative(0.007f, -0.127f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                moveToRelative(1.173f, -9.856f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -3.97f, 1.252f)
                arcToRelative(1f, 1f, 0f, false, false, 1.512f, 1.304f)
                lineToRelative(0.082f, -0.096f)
                arcToRelative(1.6f, 1.6f, 0f, true, true, 1.846f, 2.462f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, -1.641f, 2.49f)
                arcToRelative(1f, 1f, 0f, false, false, 1.996f, 0.004f)
                verticalLineToRelative(-0.117f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.259f, -0.466f)
                lineToRelative(0.075f, -0.034f)
                arcToRelative(3.61f, 3.61f, 0f, false, false, 2.338f, -3.47f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -2.497f, -3.329f)
            }
        }.build()
        return _Help!!
    }

@Suppress("ObjectPropertyName")
private var _Help: ImageVector? = null
