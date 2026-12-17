package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trmnl: ImageVector
    get() {
        if (_Trmnl != null) {
            return _Trmnl!!
        }
        _Trmnl = ImageVector.Builder(
            name = "Trmnl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.024f, 0.913f)
                lineToRelative(6.661f, 2.498f)
                lineToRelative(-1.237f, 3.299f)
                lineToRelative(-6.661f, -2.498f)
                close()
                moveTo(16.705f, 0.097f)
                lineToRelative(2.2f, 6.766f)
                lineToRelative(-3.35f, 1.09f)
                lineToRelative(-2.2f, -6.766f)
                close()
                moveTo(24f, 7.942f)
                lineToRelative(-3.917f, 5.939f)
                lineToRelative(-2.941f, -1.94f)
                lineTo(21.06f, 6f)
                close()
                moveToRelative(-1.583f, 10.593f)
                lineToRelative(-7.086f, 0.64f)
                lineToRelative(-0.317f, -3.509f)
                lineToRelative(7.086f, -0.64f)
                close()
                moveToRelative(-9.271f, 5.367f)
                lineTo(8.228f, 18.76f)
                lineToRelative(2.546f, -2.436f)
                lineToRelative(4.918f, 5.141f)
                close()
                moveToRelative(-9.976f, -3.9f)
                lineToRelative(0.953f, -7.05f)
                lineToRelative(3.491f, 0.472f)
                lineToRelative(-0.953f, 7.05f)
                close()
                moveTo(0f, 9.768f)
                lineToRelative(6.107f, -3.65f)
                lineTo(7.915f, 9.14f)
                lineToRelative(-6.107f, 3.65f)
                close()
            }
        }.build()
        return _Trmnl!!
    }

@Suppress("ObjectPropertyName")
private var _Trmnl: ImageVector? = null
