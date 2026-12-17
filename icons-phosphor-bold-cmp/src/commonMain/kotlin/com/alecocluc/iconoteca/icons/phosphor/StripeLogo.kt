package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StripeLogo: ImageVector
    get() {
        if (_StripeLogo != null) {
            return _StripeLogo!!
        }
        _StripeLogo = ImageVector.Builder(
            name = "StripeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveToRelative(-56f, -52f)
                curveToRelative(0f, -6.37f, -6.29f, -9.32f, -24f, -14.42f)
                curveToRelative(-16.14f, -4.65f, -38.23f, -11f, -38.23f, -33.58f)
                curveToRelative(0f, -20.52f, 18.15f, -36f, 42.22f, -36f)
                curveToRelative(17.24f, 0f, 32.06f, 8.14f, 38.69f, 21.24f)
                arcToRelative(12f, 12f, 0f, true, true, -21.41f, 10.84f)
                curveTo(142.8f, 95.17f, 136f, 92f, 128f, 92f)
                curveToRelative(-10.22f, 0f, -18.22f, 5.27f, -18.22f, 12f)
                curveToRelative(0f, 1.09f, 0f, 2.21f, 3.28f, 4.17f)
                curveToRelative(4.18f, 2.48f, 11f, 4.45f, 17.6f, 6.35f)
                curveToRelative(8.75f, 2.52f, 17.8f, 5.13f, 25.38f, 9.86f)
                curveToRelative(13.19f, 8.23f, 16f, 19.56f, 16f, 27.62f)
                curveToRelative(0f, 20.19f, -19.33f, 36f, -44f, 36f)
                curveToRelative(-21.26f, 0f, -39.46f, -12.35f, -43.27f, -29.38f)
                arcToRelative(12f, 12f, 0f, false, true, 23.42f, -5.24f)
                curveTo(109.3f, 158.49f, 117.21f, 164f, 128f, 164f)
                curveTo(137.44f, 164f, 148f, 158.87f, 148f, 152f)
                close()
            }
        }.build()
        return _StripeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StripeLogo: ImageVector? = null
