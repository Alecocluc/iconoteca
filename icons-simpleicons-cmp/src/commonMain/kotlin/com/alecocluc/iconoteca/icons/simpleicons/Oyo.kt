package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Oyo: ImageVector
    get() {
        if (_Oyo != null) {
            return _Oyo!!
        }
        _Oyo = ImageVector.Builder(
            name = "Oyo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.843f, 16.185f)
                curveTo(22.135f, 16.185f, 24f, 14.307f, 24f, 12f)
                curveToRelative(0f, -2.309f, -1.865f, -4.185f, -4.157f, -4.185f)
                curveToRelative(-2.293f, 0f, -4.158f, 1.876f, -4.158f, 4.185f)
                curveToRelative(0f, 2.307f, 1.865f, 4.185f, 4.158f, 4.185f)
                close()
                moveToRelative(0f, -5.677f)
                curveToRelative(0.817f, 0f, 1.482f, 0.67f, 1.482f, 1.492f)
                reflectiveCurveToRelative(-0.666f, 1.49f, -1.483f, 1.49f)
                arcTo(1.488f, 1.488f, 0f, false, true, 18.36f, 12f)
                curveToRelative(0f, -0.824f, 0.665f, -1.493f, 1.482f, -1.493f)
                close()
                moveTo(4.157f, 16.185f)
                curveToRelative(2.293f, 0f, 4.158f, -1.878f, 4.158f, -4.185f)
                curveToRelative(0f, -2.309f, -1.865f, -4.185f, -4.158f, -4.185f)
                curveTo(1.866f, 7.815f, 0f, 9.691f, 0f, 12f)
                curveToRelative(0f, 2.307f, 1.866f, 4.185f, 4.157f, 4.185f)
                close()
                moveToRelative(0f, -5.677f)
                curveToRelative(0.818f, 0f, 1.483f, 0.67f, 1.483f, 1.492f)
                reflectiveCurveToRelative(-0.665f, 1.49f, -1.483f, 1.49f)
                arcTo(1.488f, 1.488f, 0f, false, true, 2.677f, 12f)
                curveToRelative(0f, -0.824f, 0.664f, -1.493f, 1.48f, -1.493f)
                close()
                moveToRelative(7.84f, -0.094f)
                lineTo(10.722f, 7.87f)
                horizontalLineTo(7.733f)
                lineToRelative(2.791f, 5.564f)
                verticalLineToRelative(2.62f)
                horizontalLineToRelative(2.948f)
                verticalLineToRelative(-2.62f)
                lineToRelative(2.791f, -5.564f)
                horizontalLineToRelative(-2.99f)
                lineToRelative(-1.275f, 2.544f)
                close()
            }
        }.build()
        return _Oyo!!
    }

@Suppress("ObjectPropertyName")
private var _Oyo: ImageVector? = null
