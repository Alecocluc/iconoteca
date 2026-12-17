package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Materialformkdocs: ImageVector
    get() {
        if (_Materialformkdocs != null) {
            return _Materialformkdocs!!
        }
        _Materialformkdocs = ImageVector.Builder(
            name = "Materialformkdocs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.029f, 18.772f)
                lineToRelative(0.777f, 1.166f)
                lineToRelative(-5.417f, 2.709f)
                lineTo(0f, 16.451f)
                verticalLineTo(4.063f)
                lineToRelative(5.417f, -2.709f)
                lineToRelative(5.298f, 7.948f)
                lineToRelative(7.867f, -5.24f)
                lineTo(24f, 1.354f)
                verticalLineTo(16.84f)
                lineToRelative(-5.417f, 2.709f)
                close()
                moveToRelative(2.023f, -13.827f)
                verticalLineToRelative(13.253f)
                lineToRelative(3.949f, -1.975f)
                verticalLineTo(2.97f)
                close()
                moveTo(5.076f, 2.642f)
                lineTo(1.458f, 4.45f)
                lineTo(12.73f, 21.358f)
                lineToRelative(3.618f, -1.809f)
                close()
            }
        }.build()
        return _Materialformkdocs!!
    }

@Suppress("ObjectPropertyName")
private var _Materialformkdocs: ImageVector? = null
