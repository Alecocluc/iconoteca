package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UsersThree: ImageVector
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
                moveTo(164.38f, 181.1f)
                arcToRelative(52f, 52f, 0f, true, false, -72.76f, 0f)
                arcToRelative(75.89f, 75.89f, 0f, false, false, -30f, 28.89f)
                arcToRelative(12f, 12f, 0f, false, false, 20.78f, 12f)
                arcToRelative(53f, 53f, 0f, false, true, 91.22f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 20.78f, -12f)
                arcTo(75.89f, 75.89f, 0f, false, false, 164.38f, 181.1f)
                close()
                moveTo(100f, 144f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 144f)
                close()
                moveToRelative(147.21f, 9.59f)
                arcToRelative(12f, 12f, 0f, false, true, -16.81f, -2.39f)
                curveToRelative(-8.33f, -11.09f, -19.85f, -19.59f, -29.33f, -21.64f)
                arcToRelative(12f, 12f, 0f, false, true, -1.82f, -22.91f)
                arcToRelative(20f, 20f, 0f, true, false, -24.78f, -28.3f)
                arcToRelative(12f, 12f, 0f, true, true, -21f, -11.6f)
                arcToRelative(44f, 44f, 0f, true, true, 73.28f, 48.35f)
                arcToRelative(92.18f, 92.18f, 0f, false, true, 22.85f, 21.69f)
                arcTo(12f, 12f, 0f, false, true, 247.21f, 153.59f)
                close()
                moveToRelative(-192.28f, -24f)
                curveToRelative(-9.48f, 2.05f, -21f, 10.55f, -29.33f, 21.65f)
                arcTo(12f, 12f, 0f, false, true, 6.41f, 136.79f)
                arcTo(92.37f, 92.37f, 0f, false, true, 29.26f, 115.1f)
                arcToRelative(44f, 44f, 0f, true, true, 73.28f, -48.35f)
                arcToRelative(12f, 12f, 0f, true, true, -21f, 11.6f)
                arcToRelative(20f, 20f, 0f, true, false, -24.78f, 28.3f)
                arcToRelative(12f, 12f, 0f, false, true, -1.82f, 22.91f)
                close()
            }
        }.build()
        return _UsersThree!!
    }

@Suppress("ObjectPropertyName")
private var _UsersThree: ImageVector? = null
