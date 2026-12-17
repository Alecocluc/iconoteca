package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Xendit: ImageVector
    get() {
        if (_Xendit != null) {
            return _Xendit!!
        }
        _Xendit = ImageVector.Builder(
            name = "Xendit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.781f, 2.743f)
                horizontalLineTo(7.965f)
                lineToRelative(-5.341f, 9.264f)
                lineToRelative(5.341f, 9.263f)
                lineToRelative(-1.312f, 2.266f)
                lineTo(0f, 12.007f)
                lineTo(6.653f, 0.464f)
                horizontalLineToRelative(6.454f)
                lineToRelative(-1.326f, 2.279f)
                close()
                moveToRelative(-5.128f, 2.28f)
                lineToRelative(1.312f, -2.28f)
                lineTo(9.873f, 6.03f)
                lineTo(8.561f, 8.296f)
                lineTo(6.653f, 5.023f)
                close()
                moveToRelative(9.382f, -2.28f)
                lineToRelative(1.312f, 2.28f)
                lineTo(7.965f, 21.27f)
                lineToRelative(-1.312f, -2.279f)
                lineToRelative(9.382f, -16.248f)
                close()
                moveToRelative(-5.128f, 20.793f)
                lineToRelative(1.298f, -2.279f)
                horizontalLineToRelative(3.83f)
                lineTo(14.1f, 17.931f)
                lineToRelative(1.312f, -2.267f)
                lineToRelative(1.926f, 3.337f)
                lineToRelative(4.038f, -6.994f)
                lineToRelative(-5.341f, -9.264f)
                lineTo(17.347f, 0.464f)
                lineTo(24f, 12.007f)
                lineToRelative(-6.653f, 11.529f)
                horizontalLineToRelative(-6.44f)
                close()
            }
        }.build()
        return _Xendit!!
    }

@Suppress("ObjectPropertyName")
private var _Xendit: ImageVector? = null
