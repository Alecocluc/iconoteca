package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mobx: ImageVector
    get() {
        if (_Mobx != null) {
            return _Mobx!!
        }
        _Mobx = ImageVector.Builder(
            name = "Mobx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.402f, 0f)
                curveTo(0.625f, 0f, 0f, 0.625f, 0f, 1.402f)
                verticalLineToRelative(21.196f)
                curveTo(0f, 23.375f, 0.625f, 24f, 1.402f, 24f)
                horizontalLineToRelative(21.196f)
                curveToRelative(0.777f, 0f, 1.402f, -0.625f, 1.402f, -1.402f)
                verticalLineTo(1.402f)
                curveTo(24f, 0.625f, 23.375f, 0f, 22.598f, 0f)
                close()
                moveToRelative(2.882f, 5.465f)
                horizontalLineToRelative(3.038f)
                verticalLineToRelative(13.068f)
                horizontalLineTo(4.284f)
                verticalLineToRelative(-0.986f)
                horizontalLineToRelative(1.863f)
                verticalLineTo(6.45f)
                horizontalLineTo(4.284f)
                close()
                moveToRelative(12.394f, 0f)
                horizontalLineToRelative(3.038f)
                verticalLineToRelative(0.985f)
                horizontalLineToRelative(-1.863f)
                verticalLineToRelative(11.098f)
                horizontalLineToRelative(1.863f)
                verticalLineToRelative(0.986f)
                horizontalLineToRelative(-3.038f)
                close()
                moveToRelative(-7.856f, 3.55f)
                horizontalLineToRelative(1.35f)
                curveToRelative(0.108f, 0.441f, 0.234f, 0.914f, 0.378f, 1.418f)
                curveToRelative(0.153f, 0.495f, 0.31f, 0.99f, 0.472f, 1.485f)
                curveToRelative(0.171f, 0.486f, 0.342f, 0.958f, 0.513f, 1.417f)
                curveToRelative(0.171f, 0.46f, 0.333f, 0.869f, 0.486f, 1.229f)
                curveToRelative(0.153f, -0.36f, 0.315f, -0.77f, 0.486f, -1.229f)
                curveToRelative(0.171f, -0.459f, 0.338f, -0.931f, 0.5f, -1.417f)
                curveToRelative(0.17f, -0.495f, 0.328f, -0.99f, 0.472f, -1.485f)
                curveToRelative(0.153f, -0.504f, 0.284f, -0.977f, 0.392f, -1.418f)
                horizontalLineToRelative(1.296f)
                arcToRelative(34.295f, 34.295f, 0f, false, true, -1.242f, 3.78f)
                arcToRelative(56.44f, 56.44f, 0f, false, true, -1.364f, 3.24f)
                horizontalLineToRelative(-1.134f)
                arcToRelative(63.191f, 63.191f, 0f, false, true, -1.377f, -3.24f)
                arcToRelative(36.226f, 36.226f, 0f, false, true, -1.228f, -3.78f)
                close()
            }
        }.build()
        return _Mobx!!
    }

@Suppress("ObjectPropertyName")
private var _Mobx: ImageVector? = null
