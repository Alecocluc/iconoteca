package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webassembly: ImageVector
    get() {
        if (_Webassembly != null) {
            return _Webassembly!!
        }
        _Webassembly = ImageVector.Builder(
            name = "Webassembly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.745f, 0f)
                curveToRelative(0f, 0.042f, 0f, 0.085f, 0f, 0.129f)
                curveToRelative(0f, 1.52f, -1.232f, 2.752f, -2.752f, 2.752f)
                curveToRelative(-1.52f, 0f, -2.752f, -1.232f, -2.752f, -2.752f)
                curveToRelative(0f, -0.045f, 0f, -0.087f, 0f, -0.129f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(14.745f)
                close()
                moveTo(11.454f, 21.431f)
                lineToRelative(-1.169f, -5.783f)
                horizontalLineToRelative(-0.02f)
                lineToRelative(-1.264f, 5.783f)
                horizontalLineTo(7.39f)
                lineToRelative(-1.824f, -8.497f)
                horizontalLineToRelative(1.59f)
                lineToRelative(1.088f, 5.783f)
                horizontalLineToRelative(0.02f)
                lineToRelative(1.311f, -5.783f)
                horizontalLineToRelative(1.487f)
                lineToRelative(1.177f, 5.854f)
                horizontalLineToRelative(0.02f)
                lineToRelative(1.242f, -5.854f)
                horizontalLineToRelative(1.561f)
                lineToRelative(-2.027f, 8.497f)
                horizontalLineTo(11.454f)
                close()
                moveTo(20.209f, 21.431f)
                lineToRelative(-0.542f, -1.891f)
                horizontalLineToRelative(-2.861f)
                lineToRelative(-0.417f, 1.891f)
                horizontalLineToRelative(-1.59f)
                lineToRelative(2.056f, -8.497f)
                horizontalLineToRelative(2.509f)
                lineToRelative(2.5f, 8.497f)
                horizontalLineTo(20.209f)
                close()
                moveTo(17.812f, 15.028f)
                lineToRelative(-0.694f, 3.118f)
                horizontalLineToRelative(2.159f)
                lineToRelative(-0.796f, -3.118f)
                horizontalLineTo(17.812f)
                close()
            }
        }.build()
        return _Webassembly!!
    }

@Suppress("ObjectPropertyName")
private var _Webassembly: ImageVector? = null
