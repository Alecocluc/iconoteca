package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UsersThree: ImageVector
    get() {
        if (_UsersThree != null) {
            return _UsersThree!!
        }
        _UsersThree = ImageVector.Builder(
            name = "UsersThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.6f, 148.8f)
                arcToRelative(6f, 6f, 0f, false, true, -8.4f, -1.2f)
                arcTo(53.58f, 53.58f, 0f, false, false, 192f, 126f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(26f, 26f, 0f, true, false, -25.18f, -32.5f)
                arcToRelative(6f, 6f, 0f, false, true, -11.62f, -3f)
                arcToRelative(38f, 38f, 0f, true, true, 59.91f, 39.63f)
                arcTo(65.69f, 65.69f, 0f, false, true, 244.8f, 140.4f)
                arcTo(6f, 6f, 0f, false, true, 243.6f, 148.8f)
                close()
                moveTo(189.19f, 213f)
                arcToRelative(6f, 6f, 0f, false, true, -2.19f, 8.2f)
                arcToRelative(5.9f, 5.9f, 0f, false, true, -3f, 0.81f)
                arcToRelative(6f, 6f, 0f, false, true, -5.2f, -3f)
                arcToRelative(59f, 59f, 0f, false, false, -101.62f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -10.38f, -6f)
                arcTo(70.1f, 70.1f, 0f, false, true, 103f, 182.55f)
                arcToRelative(46f, 46f, 0f, true, true, 50.1f, 0f)
                arcTo(70.1f, 70.1f, 0f, false, true, 189.19f, 213f)
                close()
                moveTo(128f, 178f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 128f, 178f)
                close()
                moveTo(70f, 120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                arcTo(26f, 26f, 0f, true, true, 89.18f, 81.49f)
                arcToRelative(6f, 6f, 0f, true, false, 11.62f, -3f)
                arcToRelative(38f, 38f, 0f, true, false, -59.91f, 39.63f)
                arcTo(65.69f, 65.69f, 0f, false, false, 11.2f, 140.4f)
                arcToRelative(6f, 6f, 0f, true, false, 9.6f, 7.2f)
                arcTo(53.58f, 53.58f, 0f, false, true, 64f, 126f)
                arcTo(6f, 6f, 0f, false, false, 70f, 120f)
                close()
            }
        }.build()
        return _UsersThree!!
    }

@Suppress("ObjectPropertyName")
private var _UsersThree: ImageVector? = null
