package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserSwitch: ImageVector
    get() {
        if (_UserSwitch != null) {
            return _UserSwitch!!
        }
        _UserSwitch = ImageVector.Builder(
            name = "UserSwitch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.24f, 132.24f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(218f, 137.51f)
                verticalLineTo(128f)
                arcTo(90f, 90f, 0f, false, false, 54.87f, 75.5f)
                arcToRelative(6f, 6f, 0f, true, true, -9.74f, -7f)
                arcTo(102f, 102f, 0f, false, true, 230f, 128f)
                verticalLineToRelative(9.51f)
                lineToRelative(13.76f, -13.75f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                close()
                moveTo(210.85f, 187.5f)
                arcTo(102f, 102f, 0f, false, true, 26f, 128f)
                verticalLineToRelative(-9.51f)
                lineTo(12.24f, 132.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(38f, 118.49f)
                verticalLineTo(128f)
                arcToRelative(89.65f, 89.65f, 0f, false, false, 24.49f, 61.64f)
                arcToRelative(77.53f, 77.53f, 0f, false, true, 40f, -31.38f)
                arcToRelative(46f, 46f, 0f, true, true, 51f, 0f)
                arcToRelative(77.49f, 77.49f, 0f, false, true, 40f, 31.41f)
                arcToRelative(89.35f, 89.35f, 0f, false, false, 7.58f, -9.17f)
                arcToRelative(6f, 6f, 0f, true, true, 9.74f, 7f)
                close()
                moveTo(128f, 154f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 128f, 154f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(90.24f, 90.24f, 0f, false, false, 56.57f, -20f)
                arcToRelative(66f, 66f, 0f, false, false, -113.13f, 0f)
                arcTo(89.58f, 89.58f, 0f, false, false, 128f, 218f)
                close()
            }
        }.build()
        return _UserSwitch!!
    }

@Suppress("ObjectPropertyName")
private var _UserSwitch: ImageVector? = null
