package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Pacman: ImageVector
    get() {
        if (_Pacman != null) {
            return _Pacman!!
        }
        _Pacman = ImageVector.Builder(
            name = "Pacman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.557f, 2.015f)
                arcToRelative(10f, 10f, 0f, false, true, 7.257f, 3.744f)
                arcToRelative(1f, 1f, 0f, false, true, -0.074f, 1.331f)
                lineToRelative(-4.912f, 4.91f)
                lineToRelative(4.912f, 4.91f)
                arcToRelative(1f, 1f, 0f, false, true, 0.074f, 1.332f)
                arcToRelative(10f, 10f, 0f, true, true, -15.112f, -13.078f)
                lineToRelative(0.235f, -0.242f)
                lineToRelative(0.07f, -0.063f)
                arcToRelative(9.98f, 9.98f, 0f, false, true, 7.55f, -2.844f)
                moveToRelative(-1.057f, 3.485f)
                curveToRelative(-1.02f, 0f, -1.86f, 0.762f, -1.982f, 1.748f)
                lineToRelative(-0.013f, 0.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.005f, 0.102f)
                arcToRelative(2f, 2f, 0f, true, false, 2f, -2f)
            }
        }.build()
        return _Pacman!!
    }

@Suppress("ObjectPropertyName")
private var _Pacman: ImageVector? = null
