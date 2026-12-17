package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stackedit: ImageVector
    get() {
        if (_Stackedit != null) {
            return _Stackedit!!
        }
        _Stackedit = ImageVector.Builder(
            name = "Stackedit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 0f)
                curveTo(2.689f, 0f, 0f, 2.689f, 0f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 3.311f, 2.689f, 6f, 6f, 6f)
                horizontalLineToRelative(12f)
                curveToRelative(3.311f, 0f, 6f, -2.689f, 6f, -6f)
                verticalLineTo(6f)
                curveToRelative(0f, -3.311f, -2.689f, -6f, -6f, -6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0.227f, 1.871f)
                horizontalLineToRelative(11.546f)
                arcTo(3.98f, 3.98f, 0f, false, true, 21.75f, 5.85f)
                verticalLineToRelative(11.545f)
                arcToRelative(3.978f, 3.978f, 0f, false, true, -3.977f, 3.976f)
                horizontalLineTo(6.227f)
                arcToRelative(3.978f, 3.978f, 0f, false, true, -3.977f, -3.976f)
                verticalLineTo(5.85f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, 3.977f, -3.98f)
                close()
                moveToRelative(-0.223f, 2.31f)
                verticalLineTo(6.01f)
                horizontalLineTo(4.633f)
                verticalLineTo(7.7f)
                horizontalLineToRelative(1.37f)
                verticalLineToRelative(1.903f)
                horizontalLineToRelative(-1.37f)
                verticalLineToRelative(1.689f)
                horizontalLineToRelative(1.37f)
                verticalLineToRelative(1.828f)
                horizontalLineToRelative(1.4f)
                verticalLineToRelative(-1.828f)
                horizontalLineToRelative(1.695f)
                verticalLineToRelative(1.828f)
                horizontalLineToRelative(1.398f)
                verticalLineToRelative(-1.828f)
                horizontalLineToRelative(1.371f)
                verticalLineToRelative(-1.69f)
                horizontalLineToRelative(-1.37f)
                verticalLineToRelative(-1.9f)
                horizontalLineToRelative(1.37f)
                verticalLineTo(6.01f)
                horizontalLineToRelative(-1.37f)
                verticalLineTo(4.182f)
                horizontalLineToRelative(-1.4f)
                verticalLineTo(6.01f)
                horizontalLineTo(7.403f)
                verticalLineTo(4.182f)
                horizontalLineTo(6.004f)
                close()
                moveToRelative(1.398f, 3.52f)
                horizontalLineToRelative(1.696f)
                verticalLineToRelative(1.903f)
                horizontalLineTo(7.402f)
                verticalLineTo(7.7f)
                close()
            }
        }.build()
        return _Stackedit!!
    }

@Suppress("ObjectPropertyName")
private var _Stackedit: ImageVector? = null
