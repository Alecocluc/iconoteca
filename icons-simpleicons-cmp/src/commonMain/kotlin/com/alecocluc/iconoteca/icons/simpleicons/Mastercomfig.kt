package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mastercomfig: ImageVector
    get() {
        if (_Mastercomfig != null) {
            return _Mastercomfig!!
        }
        _Mastercomfig = ImageVector.Builder(
            name = "Mastercomfig",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.479f, 0f, 0.174f, 5.304f, 0.174f, 11.826f)
                verticalLineTo(24f)
                horizontalLineToRelative(1.337f)
                verticalLineToRelative(-6.716f)
                curveTo(3.486f, 21.064f, 7.446f, 23.65f, 12f, 23.65f)
                curveToRelative(4.554f, 0f, 8.514f, -2.586f, 10.49f, -6.367f)
                verticalLineTo(24f)
                horizontalLineToRelative(1.336f)
                verticalLineTo(11.826f)
                horizontalLineToRelative(-1.337f)
                curveToRelative(0f, 5.798f, -4.69f, 10.489f, -10.489f, 10.489f)
                curveToRelative(-5.798f, 0f, -10.49f, -4.691f, -10.49f, -10.49f)
                curveTo(1.51f, 6.028f, 6.203f, 1.338f, 12f, 1.338f)
                close()
                moveToRelative(0f, 3.72f)
                arcToRelative(8.107f, 8.107f, 0f, true, false, 0f, 16.214f)
                arcToRelative(8.107f, 8.107f, 0f, false, false, 0f, -16.215f)
                close()
                moveToRelative(0f, 1.336f)
                arcToRelative(6.77f, 6.77f, 0f, true, true, 0f, 13.538f)
                arcToRelative(6.77f, 6.77f, 0f, false, true, 0f, -13.538f)
                close()
            }
        }.build()
        return _Mastercomfig!!
    }

@Suppress("ObjectPropertyName")
private var _Mastercomfig: ImageVector? = null
