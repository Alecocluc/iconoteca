package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlesummerofcode: ImageVector
    get() {
        if (_Googlesummerofcode != null) {
            return _Googlesummerofcode!!
        }
        _Googlesummerofcode = ImageVector.Builder(
            name = "Googlesummerofcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.995f, 0f)
                lineToRelative(-0.954f, 0.954f)
                lineTo(9.24f, 2.758f)
                lineToRelative(-0.755f, 0.725f)
                horizontalLineToRelative(-4.97f)
                verticalLineToRelative(5.001f)
                lineTo(0f, 12.004f)
                lineToRelative(2.758f, 2.76f)
                lineToRelative(0.755f, 0.752f)
                verticalLineToRelative(4.973f)
                horizontalLineToRelative(4.971f)
                lineTo(11.995f, 24f)
                lineToRelative(3.523f, -3.511f)
                horizontalLineToRelative(4.961f)
                verticalLineToRelative(-4.973f)
                lineTo(24f, 12.005f)
                lineToRelative(-3.52f, -3.521f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5.01f)
                close()
                moveToRelative(0f, 5.068f)
                arcToRelative(6.928f, 6.928f, 0f, false, true, 6.94f, 6.918f)
                verticalLineToRelative(0.019f)
                arcToRelative(6.937f, 6.937f, 0f, true, true, -6.94f, -6.937f)
                close()
                moveToRelative(0.436f, 3.457f)
                lineToRelative(-1.709f, 6.339f)
                lineToRelative(0.94f, 0.253f)
                lineToRelative(1.709f, -6.339f)
                close()
                moveToRelative(1.97f, 1.047f)
                lineToRelative(-0.715f, 0.649f)
                lineToRelative(1.431f, 1.594f)
                lineToRelative(-1.431f, 1.593f)
                lineToRelative(0.725f, 0.649f)
                lineToRelative(2.013f, -2.242f)
                close()
                moveToRelative(-4.8f, 0.01f)
                lineToRelative(-2.014f, 2.242f)
                lineTo(9.6f, 14.075f)
                lineToRelative(0.725f, -0.648f)
                lineToRelative(-1.431f, -1.594f)
                lineToRelative(1.431f, -1.603f)
                close()
            }
        }.build()
        return _Googlesummerofcode!!
    }

@Suppress("ObjectPropertyName")
private var _Googlesummerofcode: ImageVector? = null
