package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Headset: ImageVector
    get() {
        if (_Headset != null) {
            return _Headset!!
        }
        _Headset = ImageVector.Builder(
            name = "Headset",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.152f, 2.879f)
                curveToRelative(-0.678f, 1.901f, -3.538f, 3.121f, -6.848f, 3.121f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                curveToRelative(1.889f, 0f, 3.482f, -0.482f, 4.334f, -1.075f)
                arcToRelative(3f, 3f, 0f, false, true, -2.334f, -2.925f)
                lineToRelative(0.001f, -3.051f)
                lineToRelative(0.004f, -0.051f)
                arcToRelative(2.995f, 2.995f, 0f, false, true, 2.995f, -2.898f)
                horizontalLineToRelative(1f)
                curveToRelative(0.351f, 0f, 0.688f, 0.06f, 1f, 0.171f)
                verticalLineToRelative(-0.171f)
                arcToRelative(7f, 7f, 0f, false, false, -13.996f, -0.24f)
                lineToRelative(-0.004f, 0.41f)
                curveToRelative(0.313f, -0.11f, 0.65f, -0.17f, 1f, -0.17f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-6f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
