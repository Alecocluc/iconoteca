package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AppleLogo: ImageVector
    get() {
        if (_AppleLogo != null) {
            return _AppleLogo!!
        }
        _AppleLogo = ImageVector.Builder(
            name = "AppleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.4f, 167.84f)
                curveTo(201.71f, 155.69f, 198f, 135.12f, 198f, 120f)
                curveToRelative(0f, -18.42f, 13.86f, -34.29f, 22.12f, -42.12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.71f)
                curveTo(208f, 57.7f, 187.07f, 50f, 168f, 50f)
                arcToRelative(70.23f, 70.23f, 0f, false, false, -40f, 12.55f)
                arcToRelative(69.6f, 69.6f, 0f, false, false, -89.31f, 8.08f)
                arcTo(72.63f, 72.63f, 0f, false, false, 18f, 123.35f)
                arcToRelative(125.11f, 125.11f, 0f, false, false, 39.53f, 88.33f)
                arcTo(37.85f, 37.85f, 0f, false, false, 83.6f, 222f)
                horizontalLineToRelative(87.7f)
                arcTo(37.83f, 37.83f, 0f, false, false, 199f, 210.07f)
                arcToRelative(122.6f, 122.6f, 0f, false, false, 17.54f, -24.2f)
                curveToRelative(6.55f, -12f, 5.77f, -13.75f, 5f, -15.48f)
                arcTo(6.07f, 6.07f, 0f, false, false, 219.4f, 167.84f)
                close()
                moveToRelative(-29.23f, 34f)
                arcTo(25.82f, 25.82f, 0f, false, true, 171.3f, 210f)
                horizontalLineTo(83.6f)
                arcTo(25.85f, 25.85f, 0f, false, true, 65.78f, 203f)
                arcTo(113.21f, 113.21f, 0f, false, true, 30f, 123f)
                arcToRelative(60.55f, 60.55f, 0f, false, true, 17.21f, -44f)
                arcTo(56.82f, 56.82f, 0f, false, true, 88f, 62f)
                horizontalLineToRelative(0.81f)
                arcToRelative(57.35f, 57.35f, 0f, false, true, 35.44f, 12.71f)
                arcToRelative(6f, 6f, 0f, false, false, 7.5f, 0f)
                arcTo(57.39f, 57.39f, 0f, false, true, 168f, 62f)
                curveToRelative(13.89f, 0f, 28.81f, 4.68f, 39.11f, 12f)
                curveToRelative(-9.44f, 10.14f, -21.1f, 26.59f, -21.1f, 46f)
                curveToRelative(0f, 23.78f, 7.81f, 42.6f, 22.66f, 54.77f)
                arcTo(107.33f, 107.33f, 0f, false, true, 190.17f, 201.89f)
                close()
                moveToRelative(-60f, -171.39f)
                arcTo(38f, 38f, 0f, false, true, 167f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineToRelative(-1f)
                arcToRelative(26f, 26f, 0f, false, false, -25.18f, 19.5f)
                arcToRelative(6f, 6f, 0f, true, true, -11.62f, -3f)
                close()
            }
        }.build()
        return _AppleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppleLogo: ImageVector? = null
