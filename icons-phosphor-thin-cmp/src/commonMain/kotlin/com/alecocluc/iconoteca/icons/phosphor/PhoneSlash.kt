package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PhoneSlash: ImageVector
    get() {
        if (_PhoneSlash != null) {
            return _PhoneSlash!!
        }
        _PhoneSlash = ImageVector.Builder(
            name = "PhoneSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, true, false, 45f, 42.69f)
                lineTo(76.52f, 77.32f)
                arcTo(137.72f, 137.72f, 0f, false, false, 27.21f, 109f)
                curveTo(8.69f, 127.53f, 6.9f, 154.83f, 22.85f, 175.4f)
                arcToRelative(12f, 12f, 0f, false, false, 13.83f, 3.77f)
                lineToRelative(49f, -17.39f)
                lineToRelative(0.15f, -0.05f)
                arcToRelative(12f, 12f, 0f, false, false, 7.31f, -8.79f)
                lineToRelative(5.9f, -29.51f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, 2.51f, -3f)
                arcToRelative(79.44f, 79.44f, 0f, false, true, 11.4f, -3f)
                lineToRelative(92.07f, 101.26f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveToRelative(48f, 75.6f)
                arcToRelative(12f, 12f, 0f, false, false, -7.72f, 9f)
                lineToRelative(-5.9f, 29.51f)
                arcToRelative(4f, 4f, 0f, false, true, -2.37f, 2.9f)
                lineToRelative(-49f, 17.38f)
                lineToRelative(-0.15f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -4.61f, -1.21f)
                curveToRelative(-13.42f, -17.29f, -11.9f, -40.25f, 3.69f, -55.84f)
                arcTo(130.06f, 130.06f, 0f, false, true, 82.33f, 83.72f)
                lineToRelative(24.44f, 26.88f)
                quadTo(102.8f, 111.58f, 98.94f, 112.91f)
                close()
                moveTo(233.15f, 175.4f)
                arcToRelative(12f, 12f, 0f, false, true, -13.83f, 3.77f)
                lineToRelative(-9.31f, -3.3f)
                arcToRelative(4f, 4f, 0f, true, true, 2.68f, -7.54f)
                lineToRelative(9.37f, 3.32f)
                lineToRelative(0.15f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, false, 4.61f, -1.21f)
                curveToRelative(13.42f, -17.29f, 11.9f, -40.25f, -3.69f, -55.84f)
                curveTo(196.66f, 88.2f, 159.34f, 74.18f, 120.72f, 76.19f)
                arcToRelative(4f, 4f, 0f, true, true, -0.41f, -8f)
                curveToRelative(40.86f, -2.12f, 80.41f, 12.74f, 108.48f, 40.8f)
                curveTo(247.31f, 127.53f, 249.1f, 154.83f, 233.15f, 175.4f)
                close()
            }
        }.build()
        return _PhoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSlash: ImageVector? = null
