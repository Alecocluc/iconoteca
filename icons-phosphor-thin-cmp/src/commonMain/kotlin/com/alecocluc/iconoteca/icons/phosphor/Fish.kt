package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Fish: ImageVector
    get() {
        if (_Fish != null) {
            return _Fish!!
        }
        _Fish = ImageVector.Builder(
            name = "Fish",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.05f, 76f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 164.05f, 76f)
                close()
                moveToRelative(40.72f, 78.54f)
                curveToRelative(-20.38f, 25.9f, -53.33f, 39.8f, -97.94f, 41.34f)
                lineToRelative(-23f, 53.74f)
                arcTo(4f, 4f, 0f, false, true, 80.12f, 252f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(4f, 4f, 0f, false, true, -3.59f, -2.89f)
                lineToRelative(-15.42f, -54f)
                lineTo(6.9f, 179.69f)
                arcToRelative(4f, 4f, 0f, false, true, -0.47f, -7.52f)
                lineToRelative(53.74f, -23f)
                curveToRelative(1.55f, -44.62f, 15.46f, -77.56f, 41.36f, -97.94f)
                curveToRelative(41.8f, -32.9f, 101.9f, -22f, 113.52f, -19.48f)
                arcToRelative(12f, 12f, 0f, false, true, 9.2f, 9.19f)
                curveTo(226.77f, 52.57f, 237.67f, 112.7f, 204.77f, 154.49f)
                close()
                moveToRelative(-32f, 17f)
                arcTo(48.07f, 48.07f, 0f, false, true, 132f, 124f)
                horizontalLineToRelative(0f)
                arcTo(48.07f, 48.07f, 0f, false, true, 84.55f, 83.2f)
                curveToRelative(-10.27f, 18f, -15.79f, 41f, -16.46f, 68.74f)
                arcToRelative(4f, 4f, 0f, false, true, -2.42f, 3.58f)
                lineTo(19.92f, 175.1f)
                lineToRelative(45.27f, 13f)
                arcToRelative(4f, 4f, 0f, false, true, 2.75f, 2.75f)
                lineToRelative(12.93f, 45.27f)
                lineToRelative(19.61f, -45.75f)
                arcToRelative(4f, 4f, 0f, false, true, 3.58f, -2.42f)
                curveTo(131.82f, 187.25f, 154.81f, 181.73f, 172.81f, 171.45f)
                close()
                moveTo(216.43f, 42.64f)
                arcToRelative(4f, 4f, 0f, false, false, -3.07f, -3.07f)
                arcToRelative(172.71f, 172.71f, 0f, false, false, -45.72f, -3.31f)
                curveTo(143f, 37.85f, 122.39f, 45f, 106.48f, 57.52f)
                arcTo(85f, 85f, 0f, false, false, 92.26f, 71.73f)
                arcToRelative(40f, 40f, 0f, false, false, 43.6f, 44.05f)
                arcToRelative(4f, 4f, 0f, false, true, 4.36f, 4.36f)
                arcToRelative(40f, 40f, 0f, false, false, 44.08f, 43.59f)
                arcToRelative(85f, 85f, 0f, false, false, 14.18f, -14.19f)
                curveToRelative(12.52f, -15.9f, 19.67f, -36.48f, 21.26f, -61.17f)
                arcTo(172.84f, 172.84f, 0f, false, false, 216.43f, 42.64f)
                close()
            }
        }.build()
        return _Fish!!
    }

@Suppress("ObjectPropertyName")
private var _Fish: ImageVector? = null
