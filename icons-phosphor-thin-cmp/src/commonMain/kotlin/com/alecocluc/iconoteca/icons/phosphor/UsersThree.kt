package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UsersThree: ImageVector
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
                moveTo(237f, 147.44f)
                arcToRelative(4f, 4f, 0f, false, true, -5.48f, -1.4f)
                curveToRelative(-8.33f, -14f, -20.93f, -22f, -34.56f, -22f)
                arcToRelative(4f, 4f, 0f, false, true, -1.2f, -0.2f)
                arcToRelative(36.76f, 36.76f, 0f, false, true, -3.8f, 0.2f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(28f, 28f, 0f, true, false, -27.12f, -35f)
                arcToRelative(4f, 4f, 0f, false, true, -7.75f, -2f)
                arcToRelative(36f, 36f, 0f, true, true, 54f, 39.48f)
                curveToRelative(10.81f, 3.85f, 20.51f, 12f, 27.31f, 23.48f)
                arcTo(4f, 4f, 0f, false, true, 237f, 147.44f)
                close()
                moveTo(187.46f, 214f)
                arcToRelative(4f, 4f, 0f, false, true, -1.46f, 5.46f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -2f, 0.54f)
                arcToRelative(4f, 4f, 0f, false, true, -3.46f, -2f)
                arcToRelative(61f, 61f, 0f, false, false, -105.08f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -6.92f, -4f)
                arcToRelative(68.35f, 68.35f, 0f, false, true, 39.19f, -31f)
                arcToRelative(44f, 44f, 0f, true, true, 40.54f, 0f)
                arcTo(68.35f, 68.35f, 0f, false, true, 187.46f, 214f)
                close()
                moveTo(128f, 180f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 180f)
                close()
                moveTo(64f, 116f)
                arcTo(28f, 28f, 0f, true, true, 91.12f, 81f)
                arcToRelative(4f, 4f, 0f, false, false, 7.75f, -2f)
                arcTo(36f, 36f, 0f, true, false, 45.3f, 118.75f)
                arcTo(63.55f, 63.55f, 0f, false, false, 12.8f, 141.6f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 4.8f)
                arcTo(55.55f, 55.55f, 0f, false, true, 64f, 124f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _UsersThree!!
    }

@Suppress("ObjectPropertyName")
private var _UsersThree: ImageVector? = null
