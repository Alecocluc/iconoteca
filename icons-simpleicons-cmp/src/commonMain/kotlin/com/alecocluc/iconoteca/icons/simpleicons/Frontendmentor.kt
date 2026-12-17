package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Frontendmentor: ImageVector
    get() {
        if (_Frontendmentor != null) {
            return _Frontendmentor!!
        }
        _Frontendmentor = ImageVector.Builder(
            name = "Frontendmentor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.1706f, 1.2719f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, -0.7186f, 0.732f)
                verticalLineToRelative(13.914f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, 0.732f, 0.732f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, 0.7318f, -0.732f)
                verticalLineTo(2.004f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, -0.7452f, -0.732f)
                close()
                moveToRelative(11.0741f, 4.1685f)
                arcToRelative(0.7339f, 0.7339f, 0f, false, false, -0.2764f, 0.063f)
                lineTo(16.686f, 8.307f)
                arcToRelative(0.7329f, 0.7329f, 0f, false, false, 0f, 1.3361f)
                lineToRelative(6.2823f, 2.8134f)
                arcToRelative(0.7378f, 0.7378f, 0f, false, false, 0.2993f, 0.0648f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, 0.2973f, -1.401f)
                lineToRelative(-4.786f, -2.1443f)
                lineToRelative(4.786f, -2.1366f)
                arcToRelative(0.7339f, 0.7339f, 0f, false, false, 0.3698f, -0.9664f)
                arcToRelative(0.7339f, 0.7339f, 0f, false, false, -0.69f, -0.4327f)
                close()
                moveToRelative(-22.499f, 5.032f)
                arcToRelative(0.7316f, 0.7316f, 0f, false, false, -0.7223f, 0.9149f)
                curveToRelative(1.736f, 6.677f, 7.7748f, 11.341f, 14.6822f, 11.341f)
                arcToRelative(0.732f, 0.732f, 0f, false, false, 0f, -1.464f)
                arcToRelative(13.7055f, 13.7055f, 0f, false, true, -13.266f, -10.2449f)
                arcToRelative(0.7316f, 0.7316f, 0f, false, false, -0.6939f, -0.547f)
                close()
            }
        }.build()
        return _Frontendmentor!!
    }

@Suppress("ObjectPropertyName")
private var _Frontendmentor: ImageVector? = null
