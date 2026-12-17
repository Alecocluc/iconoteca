package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandHeart: ImageVector
    get() {
        if (_HandHeart != null) {
            return _HandHeart!!
        }
        _HandHeart = ImageVector.Builder(
            name = "HandHeart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.12f, 142.65f)
                arcToRelative(22.43f, 22.43f, 0f, false, false, -19.55f, -3.88f)
                lineToRelative(-4.32f, 1f)
                curveTo(227f, 119.55f, 238f, 99.51f, 238f, 80f)
                curveToRelative(0f, -25.36f, -20.39f, -46f, -45.46f, -46f)
                arcTo(45.51f, 45.51f, 0f, false, false, 156f, 52f)
                arcToRelative(45.51f, 45.51f, 0f, false, false, -36.54f, -18f)
                curveTo(94.39f, 34f, 74f, 54.64f, 74f, 80f)
                curveToRelative(0f, 11.38f, 3.63f, 22.49f, 11.29f, 34.36f)
                arcToRelative(29.73f, 29.73f, 0f, false, false, -16.56f, 8.43f)
                lineTo(45.52f, 146f)
                horizontalLineTo(16f)
                arcTo(14f, 14f, 0f, false, false, 2f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, 1.46f, -0.18f)
                lineToRelative(64f, -16f)
                arcToRelative(7.16f, 7.16f, 0f, false, false, 0.89f, -0.3f)
                lineTo(225.17f, 181f)
                lineToRelative(0.33f, -0.15f)
                arcToRelative(22.6f, 22.6f, 0f, false, false, 3.62f, -38.18f)
                close()
                moveTo(119.46f, 46f)
                arcToRelative(33.16f, 33.16f, 0f, false, true, 31f, 20.28f)
                arcToRelative(6f, 6f, 0f, false, false, 11.1f, 0f)
                arcToRelative(33.16f, 33.16f, 0f, false, true, 31f, -20.28f)
                curveTo(210.68f, 46f, 226f, 61.57f, 226f, 80f)
                curveToRelative(0f, 20.24f, -16.18f, 43f, -46.8f, 65.75f)
                lineToRelative(-14.87f, 3.42f)
                arcTo(26f, 26f, 0f, false, false, 140f, 114f)
                horizontalLineTo(99.67f)
                curveTo(90.36f, 101.67f, 86f, 90.81f, 86f, 80f)
                curveTo(86f, 61.57f, 101.32f, 46f, 119.46f, 46f)
                close()
                moveTo(14f, 200f)
                verticalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(42f)
                verticalLineToRelative(44f)
                horizontalLineTo(16f)
                arcTo(2f, 2f, 0f, false, true, 14f, 200f)
                close()
                moveToRelative(206.28f, -30f)
                lineToRelative(-38.2f, 16.27f)
                lineTo(119.26f, 202f)
                horizontalLineTo(54f)
                verticalLineTo(154.49f)
                lineToRelative(23.21f, -23.22f)
                arcTo(17.88f, 17.88f, 0f, false, true, 89.94f, 126f)
                horizontalLineTo(140f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 1.34f, -0.15f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.24f, -0.06f)
                arcTo(10.6f, 10.6f, 0f, false, true, 220.28f, 170f)
                close()
            }
        }.build()
        return _HandHeart!!
    }

@Suppress("ObjectPropertyName")
private var _HandHeart: ImageVector? = null
