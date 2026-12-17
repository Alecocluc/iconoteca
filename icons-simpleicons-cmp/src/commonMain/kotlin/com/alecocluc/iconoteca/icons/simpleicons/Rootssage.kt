package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rootssage: ImageVector
    get() {
        if (_Rootssage != null) {
            return _Rootssage!!
        }
        _Rootssage = ImageVector.Builder(
            name = "Rootssage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.384f, 4.232f)
                lineToRelative(1.71f, 5.075f)
                lineToRelative(-4.478f, -3.136f)
                lineTo(0f, 9.403f)
                lineToRelative(1.753f, 5.2f)
                lineToRelative(0.01f, 0.03f)
                horizontalLineTo(7.3f)
                lineTo(2.82f, 17.77f)
                lineToRelative(1.754f, 5.2f)
                lineToRelative(0.01f, 0.03f)
                horizontalLineToRelative(5.705f)
                lineTo(12f, 17.925f)
                lineToRelative(1.7f, 5.045f)
                lineToRelative(0.01f, 0.03f)
                horizontalLineToRelative(5.707f)
                lineToRelative(1.763f, -5.23f)
                lineToRelative(-4.48f, -3.137f)
                horizontalLineToRelative(5.537f)
                lineTo(24f, 9.403f)
                lineToRelative(-4.616f, -3.232f)
                lineToRelative(-4.479f, 3.136f)
                lineToRelative(1.711f, -5.075f)
                lineTo(12f, 1f)
                close()
                moveToRelative(0.105f, 10.342f)
                lineToRelative(1.723f, -5.111f)
                horizontalLineToRelative(5.576f)
                lineToRelative(1.723f, 5.111f)
                lineToRelative(-4.51f, 3.16f)
                close()
            }
        }.build()
        return _Rootssage!!
    }

@Suppress("ObjectPropertyName")
private var _Rootssage: ImageVector? = null
