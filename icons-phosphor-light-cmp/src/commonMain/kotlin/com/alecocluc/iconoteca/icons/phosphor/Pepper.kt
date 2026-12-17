package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pepper: ImageVector
    get() {
        if (_Pepper != null) {
            return _Pepper!!
        }
        _Pepper = ImageVector.Builder(
            name = "Pepper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.57f, 42.26f)
                arcTo(38.07f, 38.07f, 0f, false, false, 128f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(26f, 26f, 0f, false, true, 25.38f, 20.35f)
                arcTo(62.08f, 62.08f, 0f, false, false, 98f, 104f)
                curveToRelative(0f, 47.75f, -26.23f, 79.68f, -78f, 94.93f)
                arcToRelative(14f, 14f, 0f, false, false, 1.56f, 27.24f)
                arcTo(262.5f, 262.5f, 0f, false, false, 66.81f, 230f)
                curveToRelative(40.36f, 0f, 85.23f, -9f, 116.19f, -35f)
                curveToRelative(25.88f, -21.71f, 39f, -52.33f, 39f, -91f)
                arcTo(62.06f, 62.06f, 0f, false, false, 165.57f, 42.26f)
                close()
                moveTo(160f, 54f)
                arcToRelative(50.09f, 50.09f, 0f, false, true, 47.82f, 35.38f)
                lineTo(192f, 97.28f)
                lineTo(162.68f, 82.62f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(128f, 97.28f)
                lineToRelative(-15.81f, -7.91f)
                arcTo(50.07f, 50.07f, 0f, false, true, 160f, 54f)
                close()
                moveToRelative(15.28f, 131.82f)
                curveTo(150.15f, 206.89f, 95.36f, 227f, 23.67f, 214.33f)
                arcTo(1.88f, 1.88f, 0f, false, true, 22f, 212.44f)
                arcToRelative(1.81f, 1.81f, 0f, false, true, 1.43f, -2f)
                curveTo(80.06f, 193.73f, 110f, 156.92f, 110f, 104f)
                curveToRelative(0f, -0.76f, 0f, -1.51f, 0.06f, -2.26f)
                lineToRelative(15.26f, 7.63f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(160f, 94.69f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineToRelative(15.26f, -7.63f)
                curveToRelative(0f, 0.75f, 0.06f, 1.5f, 0.06f, 2.26f)
                curveTo(210f, 139f, 198.32f, 166.49f, 175.28f, 185.81f)
                close()
            }
        }.build()
        return _Pepper!!
    }

@Suppress("ObjectPropertyName")
private var _Pepper: ImageVector? = null
