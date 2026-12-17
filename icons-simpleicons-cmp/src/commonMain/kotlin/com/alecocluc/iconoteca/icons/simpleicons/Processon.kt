package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Processon: ImageVector
    get() {
        if (_Processon != null) {
            return _Processon!!
        }
        _Processon = ImageVector.Builder(
            name = "Processon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.91f, 12.058f)
                curveToRelative(0f, -2.504f, 1.175f, -4.546f, 3.37f, -4.546f)
                curveToRelative(2.216f, 0f, 3.352f, 2.167f, 3.352f, 4.46f)
                curveToRelative(0f, 2.542f, -1.203f, 4.526f, -3.351f, 4.526f)
                curveToRelative(-2.129f, 0f, -3.37f, -1.965f, -3.37f, -4.44f)
                moveToRelative(9.072f, -0.183f)
                curveToRelative(0f, -3.458f, -2.09f, -6.145f, -5.653f, -6.154f)
                curveToRelative(-3.419f, 0f, -5.769f, 2.629f, -5.769f, 6.366f)
                curveToRelative(0f, 3.573f, 2.167f, 6.192f, 5.596f, 6.192f)
                curveToRelative(3.351f, 0f, 5.826f, -2.33f, 5.826f, -6.404f)
                moveToRelative(1.503f, 0.038f)
                lineToRelative(0.01f, 6.183f)
                horizontalLineToRelative(2.234f)
                verticalLineToRelative(-5.162f)
                curveToRelative(0f, -0.25f, 0.02f, -0.52f, 0.087f, -0.722f)
                curveToRelative(0.24f, -0.665f, 0.847f, -1.3f, 1.733f, -1.3f)
                curveToRelative(1.204f, 0f, 1.676f, 0.953f, 1.676f, 2.215f)
                verticalLineToRelative(4.96f)
                horizontalLineToRelative(2.215f)
                verticalLineToRelative(-5.21f)
                curveToRelative(0f, -2.784f, -1.589f, -3.776f, -3.12f, -3.776f)
                curveToRelative(-1.454f, 0f, -2.418f, 0.828f, -2.793f, 1.512f)
                horizontalLineToRelative(-0.058f)
                lineToRelative(-0.106f, -1.32f)
                horizontalLineToRelative(-1.946f)
                curveToRelative(0.048f, 0.762f, 0.068f, 1.61f, 0.068f, 2.62f)
                moveTo(20.013f, 24f)
                horizontalLineTo(3.987f)
                arcTo(3.983f, 3.983f, 0f, false, true, 0f, 20.013f)
                verticalLineTo(3.987f)
                arcTo(3.983f, 3.983f, 0f, false, true, 3.987f, 0f)
                horizontalLineToRelative(16.026f)
                arcTo(3.983f, 3.983f, 0f, false, true, 24f, 3.987f)
                verticalLineToRelative(16.026f)
                arcTo(3.983f, 3.983f, 0f, false, true, 20.013f, 24f)
            }
        }.build()
        return _Processon!!
    }

@Suppress("ObjectPropertyName")
private var _Processon: ImageVector? = null
