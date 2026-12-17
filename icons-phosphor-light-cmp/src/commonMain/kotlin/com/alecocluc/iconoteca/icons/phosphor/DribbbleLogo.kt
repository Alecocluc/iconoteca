package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DribbbleLogo: ImageVector
    get() {
        if (_DribbbleLogo != null) {
            return _DribbbleLogo!!
        }
        _DribbbleLogo = ImageVector.Builder(
            name = "DribbbleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(89.81f, 96.3f)
                curveToRelative(-3.26f, -0.19f, -6.54f, -0.3f, -9.8f, -0.3f)
                arcToRelative(166.44f, 166.44f, 0f, false, false, -45.25f, 6.29f)
                arcTo(164.28f, 164.28f, 0f, false, false, 148.33f, 96f)
                curveToRelative(-0.14f, -0.25f, -0.3f, -0.49f, -0.44f, -0.74f)
                arcToRelative(166.34f, 166.34f, 0f, false, false, 40.79f, -33.71f)
                arcTo(89.79f, 89.79f, 0f, false, true, 217.81f, 122.3f)
                close()
                moveTo(179.29f, 54.09f)
                arcToRelative(154.52f, 154.52f, 0f, false, true, -37.9f, 31.11f)
                arcTo(167f, 167f, 0f, false, false, 98.88f, 42.84f)
                arcToRelative(89.87f, 89.87f, 0f, false, true, 80.41f, 11.25f)
                close()
                moveTo(85.71f, 48.58f)
                arcToRelative(155f, 155f, 0f, false, true, 45f, 42.27f)
                arcTo(153.71f, 153.71f, 0f, false, true, 64f, 106f)
                arcToRelative(156.8f, 156.8f, 0f, false, true, -22.84f, -1.69f)
                arcTo(90.37f, 90.37f, 0f, false, true, 85.71f, 48.58f)
                close()
                moveTo(38f, 128f)
                arcToRelative(90.17f, 90.17f, 0f, false, true, 0.79f, -11.92f)
                arcTo(167.23f, 167.23f, 0f, false, false, 64f, 118f)
                arcToRelative(165.69f, 165.69f, 0f, false, false, 73.29f, -17f)
                curveToRelative(0.22f, 0.37f, 0.46f, 0.73f, 0.67f, 1.1f)
                arcTo(152.2f, 152.2f, 0f, false, true, 151.34f, 132f)
                arcToRelative(164.57f, 164.57f, 0f, false, false, -26.09f, 12.11f)
                arcTo(167f, 167f, 0f, false, false, 69.57f, 196.4f)
                arcTo(89.84f, 89.84f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(41.19f, 75.58f)
                arcToRelative(155.24f, 155.24f, 0f, false, true, 52.05f, -49.12f)
                arcToRelative(152.9f, 152.9f, 0f, false, true, 23.38f, -10.93f)
                arcToRelative(154.31f, 154.31f, 0f, false, true, 4.3f, 36.16f)
                arcToRelative(154.78f, 154.78f, 0f, false, true, -3.81f, 34.13f)
                arcToRelative(89.88f, 89.88f, 0f, false, true, -75.92f, -10.24f)
                close()
                moveToRelative(89.24f, 4.81f)
                arcToRelative(166.76f, 166.76f, 0f, false, false, 2.49f, -28.7f)
                arcToRelative(166.67f, 166.67f, 0f, false, false, -4.86f, -39.87f)
                arcTo(154.6f, 154.6f, 0f, false, true, 208f, 134f)
                curveToRelative(3.25f, 0f, 6.52f, 0.11f, 9.77f, 0.32f)
                arcTo(90.16f, 90.16f, 0f, false, true, 168.43f, 208.39f)
                close()
            }
        }.build()
        return _DribbbleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DribbbleLogo: ImageVector? = null
