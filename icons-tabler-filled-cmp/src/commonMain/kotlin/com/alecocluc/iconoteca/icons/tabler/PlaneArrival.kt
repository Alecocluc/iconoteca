package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PlaneArrival: ImageVector
    get() {
        if (_PlaneArrival != null) {
            return _PlaneArrival!!
        }
        _PlaneArrival = ImageVector.Builder(
            name = "PlaneArrival",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.466f, 2.271f)
                lineToRelative(2.898f, 0.777f)
                arcToRelative(1f, 1f, 0f, false, true, 0.708f, 0.711f)
                lineToRelative(1.904f, 7.235f)
                lineToRelative(4.255f, 1.141f)
                arcToRelative(3f, 3f, 0f, true, true, -1.539f, 5.799f)
                lineToRelative(-14.489f, -3.882f)
                arcToRelative(1f, 1f, 0f, false, true, -0.72f, -0.765f)
                lineToRelative(-1.347f, -6.572f)
                arcToRelative(1f, 1f, 0f, false, true, 1.239f, -1.167f)
                lineToRelative(2.898f, 0.776f)
                arcToRelative(1f, 1f, 0f, false, true, 0.607f, 0.466f)
                lineToRelative(1.207f, 2.091f)
                lineToRelative(1.217f, 0.326f)
                lineToRelative(-0.098f, -5.954f)
                arcToRelative(1f, 1f, 0f, false, true, 1.259f, -0.982f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-18f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
            }
        }.build()
        return _PlaneArrival!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneArrival: ImageVector? = null
