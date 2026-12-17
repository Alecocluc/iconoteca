package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Revealdotjs: ImageVector
    get() {
        if (_Revealdotjs != null) {
            return _Revealdotjs!!
        }
        _Revealdotjs = ImageVector.Builder(
            name = "Revealdotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.271f, 1.352f)
                arcToRelative(0.774f, 0.774f, 0f, false, false, -0.787f, 0.775f)
                verticalLineToRelative(19.761f)
                curveToRelative(0f, 0.49f, 0.45f, 0.857f, 0.93f, 0.758f)
                lineToRelative(6.676f, -1.382f)
                lineToRelative(-2.77f, -0.614f)
                lineToRelative(-3.675f, 0.762f)
                verticalLineTo(2.607f)
                lineToRelative(3.101f, 0.686f)
                lineToRelative(2.777f, -0.574f)
                lineToRelative(-6.097f, -1.35f)
                arcToRelative(0.774f, 0.774f, 0f, false, false, -0.155f, -0.017f)
                close()
                moveToRelative(15.315f, 0.002f)
                lineTo(5.145f, 4.344f)
                verticalLineToRelative(15.092f)
                lineToRelative(14.43f, 3.195f)
                arcToRelative(0.774f, 0.774f, 0f, false, false, 0.94f, -0.758f)
                verticalLineTo(2.111f)
                arcToRelative(0.773f, 0.773f, 0f, false, false, -0.93f, -0.757f)
                close()
                moveTo(2.984f, 4.79f)
                lineToRelative(-2.367f, 0.49f)
                arcTo(0.774f, 0.774f, 0f, false, false, 0f, 6.04f)
                verticalLineToRelative(11.639f)
                arcToRelative(0.774f, 0.774f, 0f, false, false, 0.607f, 0.754f)
                lineToRelative(2.377f, 0.525f)
                verticalLineTo(4.791f)
                close()
                moveToRelative(18.034f, 0.252f)
                verticalLineTo(6.23f)
                lineToRelative(1.822f, 0.405f)
                verticalLineToRelative(11.011f)
                lineToRelative(-1.822f, 0.377f)
                verticalLineToRelative(1.186f)
                lineToRelative(2.365f, -0.49f)
                arcTo(0.774f, 0.774f, 0f, false, false, 24f, 17.96f)
                verticalLineTo(6.322f)
                arcToRelative(0.774f, 0.774f, 0f, false, false, -0.607f, -0.754f)
                lineToRelative(-2.375f, -0.525f)
                close()
            }
        }.build()
        return _Revealdotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Revealdotjs: ImageVector? = null
