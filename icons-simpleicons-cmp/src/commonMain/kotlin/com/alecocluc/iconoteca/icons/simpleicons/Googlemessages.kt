package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlemessages: ImageVector
    get() {
        if (_Googlemessages != null) {
            return _Googlemessages!!
        }
        _Googlemessages = ImageVector.Builder(
            name = "Googlemessages",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveTo(4.911f, 7.089f)
                horizontalLineToRelative(11.456f)
                arcToRelative(2.197f, 2.197f, 0f, false, true, 2.165f, 2.19f)
                verticalLineToRelative(5.863f)
                arcToRelative(2.213f, 2.213f, 0f, false, true, -2.177f, 2.178f)
                horizontalLineTo(8.04f)
                curveToRelative(-1.174f, 0f, -2.04f, -0.99f, -2.04f, -2.178f)
                verticalLineToRelative(-4.639f)
                lineTo(4.503f, 7.905f)
                curveToRelative(-0.31f, -0.42f, -0.05f, -0.816f, 0.408f, -0.816f)
                close()
                moveToRelative(3.415f, 2.19f)
                curveToRelative(-0.347f, 0f, -0.68f, 0.21f, -0.68f, 0.544f)
                curveToRelative(0f, 0.334f, 0.333f, 0.544f, 0.68f, 0.544f)
                horizontalLineToRelative(7.905f)
                curveToRelative(0.346f, 0f, 0.68f, -0.21f, 0.68f, -0.544f)
                curveToRelative(0f, -0.334f, -0.334f, -0.545f, -0.68f, -0.545f)
                close()
                moveToRelative(0f, 2.177f)
                curveToRelative(-0.347f, 0f, -0.68f, 0.21f, -0.68f, 0.544f)
                curveToRelative(0f, 0.334f, 0.333f, 0.544f, 0.68f, 0.544f)
                horizontalLineToRelative(7.905f)
                curveToRelative(0.346f, 0f, 0.68f, -0.21f, 0.68f, -0.544f)
                curveToRelative(0f, -0.334f, -0.334f, -0.544f, -0.68f, -0.544f)
                close()
                moveToRelative(-0.013f, 2.19f)
                curveToRelative(-0.346f, 0f, -0.68f, 0.21f, -0.68f, 0.544f)
                curveToRelative(0f, 0.334f, 0.334f, 0.544f, 0.68f, 0.544f)
                horizontalLineToRelative(5.728f)
                curveToRelative(0.347f, 0f, 0.68f, -0.21f, 0.68f, -0.544f)
                curveToRelative(0f, -0.334f, -0.333f, -0.545f, -0.68f, -0.545f)
                close()
            }
        }.build()
        return _Googlemessages!!
    }

@Suppress("ObjectPropertyName")
private var _Googlemessages: ImageVector? = null
