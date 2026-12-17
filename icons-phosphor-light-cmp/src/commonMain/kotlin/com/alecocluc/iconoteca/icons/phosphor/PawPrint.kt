package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PawPrint: ImageVector
    get() {
        if (_PawPrint != null) {
            return _PawPrint!!
        }
        _PawPrint = ImageVector.Builder(
            name = "PawPrint",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 82f)
                arcToRelative(26f, 26f, 0f, true, false, 26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 212f, 82f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 212f, 122f)
                close()
                moveTo(70f, 108f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 70f, 108f)
                close()
                moveTo(44f, 122f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 44f, 122f)
                close()
                moveTo(92f, 86f)
                arcTo(26f, 26f, 0f, true, false, 66f, 60f)
                arcTo(26f, 26f, 0f, false, false, 92f, 86f)
                close()
                moveToRelative(0f, -40f)
                arcTo(14f, 14f, 0f, true, true, 78f, 60f)
                arcTo(14f, 14f, 0f, false, true, 92f, 46f)
                close()
                moveToRelative(72f, 40f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, -26f)
                arcTo(26f, 26f, 0f, false, false, 164f, 86f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 164f, 46f)
                close()
                moveToRelative(22.15f, 104.61f)
                arcToRelative(37.32f, 37.32f, 0f, false, true, -17.82f, -22.33f)
                arcToRelative(42f, 42f, 0f, false, false, -80.66f, 0f)
                arcTo(37.26f, 37.26f, 0f, false, true, 69.9f, 150.58f)
                arcTo(38f, 38f, 0f, false, false, 88f, 222f)
                arcToRelative(37.58f, 37.58f, 0f, false, false, 14.76f, -3f)
                arcToRelative(66.14f, 66.14f, 0f, false, true, 50.41f, 0f)
                arcTo(37.66f, 37.66f, 0f, false, false, 168f, 222f)
                arcToRelative(38f, 38f, 0f, false, false, 18.15f, -71.39f)
                close()
                moveTo(168f, 210f)
                arcToRelative(25.93f, 25.93f, 0f, false, true, -10.21f, -2.08f)
                arcToRelative(78.15f, 78.15f, 0f, false, false, -59.65f, 0f)
                arcTo(26f, 26f, 0f, false, true, 75.68f, 161.1f)
                arcToRelative(49.28f, 49.28f, 0f, false, false, 23.51f, -29.48f)
                arcToRelative(30f, 30f, 0f, false, true, 57.62f, 0f)
                arcToRelative(49.27f, 49.27f, 0f, false, false, 23.57f, 29.5f)
                arcTo(26f, 26f, 0f, false, true, 168f, 210f)
                close()
            }
        }.build()
        return _PawPrint!!
    }

@Suppress("ObjectPropertyName")
private var _PawPrint: ImageVector? = null
