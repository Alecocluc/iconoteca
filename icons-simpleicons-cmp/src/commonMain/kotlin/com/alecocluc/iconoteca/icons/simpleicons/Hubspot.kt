package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hubspot: ImageVector
    get() {
        if (_Hubspot != null) {
            return _Hubspot!!
        }
        _Hubspot = ImageVector.Builder(
            name = "Hubspot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.164f, 7.93f)
                verticalLineTo(5.084f)
                arcToRelative(2.198f, 2.198f, 0f, false, false, 1.267f, -1.978f)
                verticalLineToRelative(-0.067f)
                arcTo(2.2f, 2.2f, 0f, false, false, 17.238f, 0.845f)
                horizontalLineToRelative(-0.067f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -2.193f, 2.193f)
                verticalLineToRelative(0.067f)
                arcToRelative(2.196f, 2.196f, 0f, false, false, 1.252f, 1.973f)
                lineToRelative(0.013f, 0.006f)
                verticalLineToRelative(2.852f)
                arcToRelative(6.22f, 6.22f, 0f, false, false, -2.969f, 1.31f)
                lineToRelative(0.012f, -0.01f)
                lineToRelative(-7.828f, -6.095f)
                arcTo(2.497f, 2.497f, 0f, true, false, 4.3f, 4.656f)
                lineToRelative(-0.012f, 0.006f)
                lineToRelative(7.697f, 5.991f)
                arcToRelative(6.176f, 6.176f, 0f, false, false, -1.038f, 3.446f)
                curveToRelative(0f, 1.343f, 0.425f, 2.588f, 1.147f, 3.607f)
                lineToRelative(-0.013f, -0.02f)
                lineToRelative(-2.342f, 2.343f)
                arcToRelative(1.968f, 1.968f, 0f, false, false, -0.58f, -0.095f)
                horizontalLineToRelative(-0.002f)
                arcToRelative(2.033f, 2.033f, 0f, true, false, 2.033f, 2.033f)
                arcToRelative(1.978f, 1.978f, 0f, false, false, -0.1f, -0.595f)
                lineToRelative(0.005f, 0.014f)
                lineToRelative(2.317f, -2.317f)
                arcToRelative(6.247f, 6.247f, 0f, true, false, 4.782f, -11.134f)
                lineToRelative(-0.036f, -0.005f)
                close()
                moveToRelative(-0.964f, 9.378f)
                arcToRelative(3.206f, 3.206f, 0f, true, true, 3.215f, -3.207f)
                verticalLineToRelative(0.002f)
                arcToRelative(3.206f, 3.206f, 0f, false, true, -3.207f, 3.207f)
                close()
            }
        }.build()
        return _Hubspot!!
    }

@Suppress("ObjectPropertyName")
private var _Hubspot: ImageVector? = null
