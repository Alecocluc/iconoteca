package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Racket: ImageVector
    get() {
        if (_Racket != null) {
            return _Racket!!
        }
        _Racket = ImageVector.Builder(
            name = "Racket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, -4.104f, 0.721f)
                curveToRelative(4.872f, 2.556f, 11.316f, 10.893f, 13.547f, 18.686f)
                arcTo(11.957f, 11.957f, 0f, false, false, 24f, 12f)
                curveToRelative(0f, -6.627f, -5.373f, -12f, -12f, -12f)
                close()
                moveTo(4.093f, 2.974f)
                arcTo(11.971f, 11.971f, 0f, false, false, 0f, 12f)
                curveToRelative(0f, 3.026f, 1.12f, 5.789f, 2.968f, 7.9f)
                curveToRelative(1.629f, -4.894f, 4.691f, -9.611f, 7.313f, -12.246f)
                curveToRelative(-1.872f, -2.016f, -3.968f, -3.618f, -6.188f, -4.68f)
                close()
                moveToRelative(2.276f, 19.625f)
                arcTo(11.947f, 11.947f, 0f, false, false, 12f, 24f)
                curveToRelative(2.092f, 0f, 4.059f, -0.536f, 5.772f, -1.478f)
                curveToRelative(-0.987f, -4.561f, -2.851f, -8.739f, -5.28f, -12.147f)
                curveToRelative(-2.597f, 2.8f, -5.186f, 7.702f, -6.123f, 12.224f)
                close()
            }
        }.build()
        return _Racket!!
    }

@Suppress("ObjectPropertyName")
private var _Racket: ImageVector? = null
