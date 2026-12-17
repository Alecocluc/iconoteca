package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Riotgames: ImageVector
    get() {
        if (_Riotgames != null) {
            return _Riotgames!!
        }
        _Riotgames = ImageVector.Builder(
            name = "Riotgames",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.458f, 0.86f)
                lineTo(0f, 7.093f)
                lineToRelative(3.353f, 12.761f)
                lineToRelative(2.552f, -0.313f)
                lineToRelative(-0.701f, -8.024f)
                lineToRelative(0.838f, -0.373f)
                lineToRelative(1.447f, 8.202f)
                lineToRelative(4.361f, -0.535f)
                lineToRelative(-0.775f, -8.857f)
                lineToRelative(0.83f, -0.37f)
                lineToRelative(1.591f, 9.025f)
                lineToRelative(4.412f, -0.542f)
                lineToRelative(-0.849f, -9.708f)
                lineToRelative(0.84f, -0.374f)
                lineToRelative(1.74f, 9.87f)
                lineTo(24f, 17.318f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(0.316f, 19.356f)
                lineToRelative(0.222f, 1.256f)
                lineTo(24f, 23.14f)
                verticalLineToRelative(-4.18f)
                lineToRelative(-10.22f, 1.256f)
                close()
            }
        }.build()
        return _Riotgames!!
    }

@Suppress("ObjectPropertyName")
private var _Riotgames: ImageVector? = null
