package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clyp: ImageVector
    get() {
        if (_Clyp != null) {
            return _Clyp!!
        }
        _Clyp = ImageVector.Builder(
            name = "Clyp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9995f, 17.9583f)
                arcToRelative(1.137f, 1.137f, 0f, false, true, -1.137f, -1.136f)
                verticalLineTo(7.2347f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.275f, 0f)
                verticalLineToRelative(9.5896f)
                curveToRelative(0f, 0.626f, -0.51f, 1.134f, -1.138f, 1.134f)
                moveToRelative(7.4397f, 2.4398f)
                arcToRelative(1.137f, 1.137f, 0f, false, true, -1.14f, -1.1379f)
                verticalLineTo(4.7958f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.276f, 0f)
                verticalLineToRelative(14.4654f)
                curveToRelative(0f, 0.627f, -0.51f, 1.136f, -1.138f, 1.136f)
                moveTo(15.7193f, 24f)
                arcToRelative(1.137f, 1.137f, 0f, false, true, -1.138f, -1.136f)
                verticalLineTo(1.138f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.276f, 0f)
                verticalLineToRelative(21.726f)
                curveToRelative(0f, 0.627f, -0.509f, 1.136f, -1.138f, 1.136f)
                moveToRelative(-7.4366f, -3.1599f)
                arcToRelative(1.137f, 1.137f, 0f, false, true, -1.138f, -1.136f)
                verticalLineTo(4.2979f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.276f, 0f)
                verticalLineToRelative(15.4064f)
                curveToRelative(0f, 0.628f, -0.51f, 1.137f, -1.138f, 1.137f)
                moveToRelative(-3.7199f, -4.9889f)
                arcToRelative(1.137f, 1.137f, 0f, false, true, -1.138f, -1.135f)
                verticalLineTo(9.2857f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.276f, 0f)
                verticalLineToRelative(5.4318f)
                curveToRelative(0f, 0.626f, -0.51f, 1.135f, -1.138f, 1.135f)
                close()
            }
        }.build()
        return _Clyp!!
    }

@Suppress("ObjectPropertyName")
private var _Clyp: ImageVector? = null
