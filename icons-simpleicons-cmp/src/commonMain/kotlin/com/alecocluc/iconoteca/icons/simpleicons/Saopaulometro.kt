package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Saopaulometro: ImageVector
    get() {
        if (_Saopaulometro != null) {
            return _Saopaulometro!!
        }
        _Saopaulometro = ImageVector.Builder(
            name = "Saopaulometro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.366f, 6.543f)
                lineToRelative(5.092f, 5.456f)
                lineToRelative(-5.092f, 5.456f)
                verticalLineTo(6.543f)
                close()
                moveTo(24f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(-5.542f, 11.999f)
                lineToRelative(1.747f, -1.872f)
                lineTo(11.976f, 1.9f)
                lineToRelative(-8.227f, 8.228f)
                lineToRelative(1.747f, 1.871f)
                lineToRelative(-1.747f, 1.871f)
                lineToRelative(8.227f, 8.229f)
                lineToRelative(8.228f, -8.229f)
                lineToRelative(-1.746f, -1.871f)
                close()
                moveToRelative(-7.87f, 5.455f)
                verticalLineTo(6.543f)
                lineToRelative(-5.092f, 5.456f)
                lineToRelative(5.092f, 5.455f)
                close()
            }
        }.build()
        return _Saopaulometro!!
    }

@Suppress("ObjectPropertyName")
private var _Saopaulometro: ImageVector? = null
