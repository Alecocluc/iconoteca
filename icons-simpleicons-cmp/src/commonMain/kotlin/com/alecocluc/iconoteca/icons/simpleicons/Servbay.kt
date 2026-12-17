package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Servbay: ImageVector
    get() {
        if (_Servbay != null) {
            return _Servbay!!
        }
        _Servbay = ImageVector.Builder(
            name = "Servbay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.201f, 0.028f)
                arcToRelative(0.505f, 0.505f, 0f, false, true, 0.643f, 0.313f)
                curveToRelative(0.04f, 0.11f, 0.043f, 0.23f, 0.006f, 0.341f)
                lineToRelative(-2.258f, 6.356f)
                arcToRelative(0.512f, 0.512f, 0f, false, true, -0.319f, 0.302f)
                lineTo(1f, 11.168f)
                lineToRelative(2.665f, -7.33f)
                arcToRelative(0.513f, 0.513f, 0f, false, true, 0.319f, -0.302f)
                lineTo(14.2f, 0.028f)
                horizontalLineToRelative(0.001f)
                close()
                moveTo(1f, 11.757f)
                lineToRelative(2.776f, 4.05f)
                arcToRelative(0.55f, 0.55f, 0f, false, false, 0.622f, 0.227f)
                lineToRelative(5.12f, -1.892f)
                arcToRelative(0.483f, 0.483f, 0f, false, false, 0.29f, -0.653f)
                lineToRelative(-0.03f, -0.063f)
                lineTo(7.412f, 9.62f)
                lineTo(1f, 11.756f)
                close()
                moveToRelative(8.799f, 12.215f)
                arcToRelative(0.505f, 0.505f, 0f, false, true, -0.643f, -0.312f)
                arcToRelative(0.517f, 0.517f, 0f, false, true, -0.006f, -0.342f)
                lineToRelative(2.235f, -6.365f)
                arcToRelative(0.513f, 0.513f, 0f, false, true, 0.319f, -0.3f)
                lineTo(23f, 12.832f)
                lineToRelative(-2.665f, 7.33f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.318f, 0.3f)
                lineToRelative(-10.218f, 3.51f)
                verticalLineToRelative(-0.001f)
                close()
                moveTo(20.437f, 8.079f)
                arcToRelative(0.55f, 0.55f, 0f, false, false, -0.622f, -0.226f)
                lineToRelative(-5.12f, 1.893f)
                arcToRelative(0.483f, 0.483f, 0f, false, false, -0.29f, 0.65f)
                lineToRelative(0.03f, 0.064f)
                lineToRelative(2.336f, 3.85f)
                lineToRelative(6.215f, -2.12f)
                lineToRelative(-2.55f, -4.11f)
                horizontalLineToRelative(0.001f)
                close()
            }
        }.build()
        return _Servbay!!
    }

@Suppress("ObjectPropertyName")
private var _Servbay: ImageVector? = null
