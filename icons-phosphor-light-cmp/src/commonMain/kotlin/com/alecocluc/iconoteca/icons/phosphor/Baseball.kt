package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Baseball: ImageVector
    get() {
        if (_Baseball != null) {
            return _Baseball!!
        }
        _Baseball = ImageVector.Builder(
            name = "Baseball",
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
                moveToRelative(67.31f, 161.67f)
                curveToRelative(-1f, -1.12f, -2f, -2.26f, -2.9f, -3.42f)
                arcToRelative(6f, 6f, 0f, false, false, -9.36f, 7.5f)
                curveToRelative(1.19f, 1.49f, 2.43f, 2.94f, 3.71f, 4.37f)
                arcToRelative(89.84f, 89.84f, 0f, false, true, -117.52f, 0f)
                curveToRelative(1.28f, -1.43f, 2.52f, -2.88f, 3.71f, -4.37f)
                arcToRelative(6f, 6f, 0f, false, false, -9.36f, -7.5f)
                curveToRelative(-0.93f, 1.16f, -1.91f, 2.3f, -2.9f, 3.42f)
                arcToRelative(89.8f, 89.8f, 0f, false, true, 0f, -119.34f)
                curveToRelative(1f, 1.12f, 2f, 2.26f, 2.9f, 3.42f)
                arcTo(6f, 6f, 0f, false, false, 68.28f, 74f)
                arcTo(6f, 6f, 0f, false, false, 73f, 64.25f)
                curveToRelative(-1.19f, -1.49f, -2.43f, -2.94f, -3.71f, -4.37f)
                arcToRelative(89.84f, 89.84f, 0f, false, true, 117.52f, 0f)
                curveToRelative(-1.28f, 1.43f, -2.52f, 2.88f, -3.71f, 4.37f)
                arcToRelative(6f, 6f, 0f, true, false, 9.36f, 7.5f)
                curveToRelative(0.93f, -1.16f, 1.91f, -2.3f, 2.9f, -3.42f)
                arcToRelative(89.8f, 89.8f, 0f, false, true, 0f, 119.34f)
                close()
                moveTo(93.92f, 145f)
                arcToRelative(101.43f, 101.43f, 0f, false, true, -4.4f, 17f)
                arcToRelative(6f, 6f, 0f, true, true, -11.31f, -4f)
                arcToRelative(89.91f, 89.91f, 0f, false, false, 3.87f, -15f)
                arcToRelative(6f, 6f, 0f, true, true, 11.84f, 2f)
                close()
                moveToRelative(0f, -34f)
                arcTo(6f, 6f, 0f, false, true, 89f, 117.92f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -5.91f, -5f)
                arcToRelative(89.91f, 89.91f, 0f, false, false, -3.87f, -15f)
                arcToRelative(6f, 6f, 0f, true, true, 11.31f, -4f)
                arcTo(101.43f, 101.43f, 0f, false, true, 93.92f, 111f)
                close()
                moveToRelative(83.87f, 47f)
                arcToRelative(6f, 6f, 0f, true, true, -11.31f, 4f)
                arcToRelative(101.43f, 101.43f, 0f, false, true, -4.4f, -17f)
                arcToRelative(6f, 6f, 0f, true, true, 11.84f, -2f)
                arcTo(89.91f, 89.91f, 0f, false, false, 177.79f, 158f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(89.91f, 89.91f, 0f, false, false, -3.87f, 15f)
                arcToRelative(6f, 6f, 0f, false, true, -5.91f, 5f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, -1f, -0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -4.93f, -6.91f)
                arcToRelative(101.43f, 101.43f, 0f, false, true, 4.4f, -17f)
                arcToRelative(6f, 6f, 0f, true, true, 11.31f, 4f)
                close()
            }
        }.build()
        return _Baseball!!
    }

@Suppress("ObjectPropertyName")
private var _Baseball: ImageVector? = null
