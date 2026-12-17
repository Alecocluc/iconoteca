package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Users: ImageVector
    get() {
        if (_Users != null) {
            return _Users!!
        }
        _Users = ImageVector.Builder(
            name = "Users",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112.6f, 158.43f)
                arcToRelative(58f, 58f, 0f, true, false, -57.2f, 0f)
                arcTo(93.83f, 93.83f, 0f, false, false, 5.21f, 196.72f)
                arcToRelative(6f, 6f, 0f, false, false, 10.05f, 6.56f)
                arcToRelative(82f, 82f, 0f, false, true, 137.48f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 10f, -6.56f)
                arcTo(93.83f, 93.83f, 0f, false, false, 112.6f, 158.43f)
                close()
                moveTo(38f, 108f)
                arcToRelative(46f, 46f, 0f, true, true, 46f, 46f)
                arcTo(46.06f, 46.06f, 0f, false, true, 38f, 108f)
                close()
                moveToRelative(211f, 97f)
                arcToRelative(6f, 6f, 0f, false, true, -8.3f, -1.74f)
                arcTo(81.8f, 81.8f, 0f, false, false, 172f, 166f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(46f, 46f, 0f, true, false, -17.08f, -88.73f)
                arcToRelative(6f, 6f, 0f, true, true, -4.46f, -11.14f)
                arcToRelative(58f, 58f, 0f, false, true, 50.14f, 104.3f)
                arcToRelative(93.83f, 93.83f, 0f, false, true, 50.19f, 38.29f)
                arcTo(6f, 6f, 0f, false, true, 249f, 205f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
