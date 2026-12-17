package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PhonePlus: ImageVector
    get() {
        if (_PhonePlus != null) {
            return _PhonePlus!!
        }
        _PhonePlus = ImageVector.Builder(
            name = "PhonePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(223.94f, 174.08f)
                arcTo(48.33f, 48.33f, 0f, false, true, 176f, 216f)
                arcTo(136f, 136f, 0f, false, true, 40f, 80f)
                arcTo(48.33f, 48.33f, 0f, false, true, 81.92f, 32.06f)
                arcToRelative(8f, 8f, 0f, false, true, 8.3f, 4.8f)
                lineToRelative(21.13f, 47.2f)
                arcToRelative(8f, 8f, 0f, false, true, -0.66f, 7.53f)
                lineTo(89.32f, 117f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, -0.54f, 7.81f)
                curveToRelative(8.27f, 16.93f, 25.77f, 34.22f, 42.75f, 42.41f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 7.83f, -0.59f)
                lineToRelative(25f, -21.3f)
                arcToRelative(8f, 8f, 0f, false, true, 7.59f, -0.69f)
                lineToRelative(47.16f, 21.13f)
                arcTo(8f, 8f, 0f, false, true, 223.94f, 174.08f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.36f, 158.46f)
                lineToRelative(-47.1f, -21.11f)
                lineToRelative(-0.12f, -0.06f)
                arcToRelative(16f, 16f, 0f, false, false, -15.18f, 1.4f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, -0.75f, 0.56f)
                lineTo(134.87f, 160f)
                curveToRelative(-15.42f, -7.49f, -31.34f, -23.29f, -38.83f, -38.51f)
                lineToRelative(20.78f, -24.71f)
                curveToRelative(0.2f, -0.25f, 0.39f, -0.5f, 0.57f, -0.77f)
                arcToRelative(16f, 16f, 0f, false, false, 1.32f, -15.06f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, 0f, -0.12f)
                lineTo(97.54f, 33.64f)
                arcToRelative(16f, 16f, 0f, false, false, -16.62f, -9.52f)
                arcTo(56.26f, 56.26f, 0f, false, false, 32f, 80f)
                curveToRelative(0f, 79.4f, 64.6f, 144f, 144f, 144f)
                arcToRelative(56.26f, 56.26f, 0f, false, false, 55.88f, -48.92f)
                arcTo(16f, 16f, 0f, false, false, 222.36f, 158.46f)
                close()
                moveTo(176f, 208f)
                arcTo(128.14f, 128.14f, 0f, false, true, 48f, 80f)
                arcTo(40.2f, 40.2f, 0f, false, true, 82.87f, 40f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, 0.12f)
                lineToRelative(21f, 47f)
                lineTo(83.2f, 111.86f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -0.57f, 0.77f)
                arcToRelative(16f, 16f, 0f, false, false, -1f, 15.7f)
                curveToRelative(9.06f, 18.53f, 27.73f, 37.06f, 46.46f, 46.11f)
                arcToRelative(16f, 16f, 0f, false, false, 15.75f, -1.14f)
                arcToRelative(6.92f, 6.92f, 0f, false, false, 0.74f, -0.57f)
                lineTo(168.89f, 152f)
                lineToRelative(47f, 21.06f)
                horizontalLineToRelative(0f)
                reflectiveCurveToRelative(0.08f, 0f, 0.11f, 0f)
                arcTo(40.21f, 40.21f, 0f, false, true, 176f, 208f)
                close()
                moveTo(144f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(64f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(192f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 72f)
                close()
            }
        }.build()
        return _PhonePlus!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePlus: ImageVector? = null
