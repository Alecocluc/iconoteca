package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 36f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 36f)
                close()
                moveTo(215.42f, 140.78f)
                lineToRelative(-45.25f, -51.3f)
                arcToRelative(28f, 28f, 0f, false, false, -21f, -9.48f)
                horizontalLineTo(106.83f)
                arcToRelative(28f, 28f, 0f, false, false, -21f, 9.48f)
                lineToRelative(-45.25f, 51.3f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, 22.69f)
                lineTo(89f, 142.7f)
                lineToRelative(-19.7f, 74.88f)
                arcToRelative(16f, 16f, 0f, false, false, 29.08f, 13.35f)
                lineTo(128f, 180f)
                lineToRelative(29.58f, 51f)
                arcToRelative(16f, 16f, 0f, false, false, 29.08f, -13.35f)
                lineTo(167f, 142.7f)
                lineToRelative(25.9f, 20.77f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, -22.69f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
