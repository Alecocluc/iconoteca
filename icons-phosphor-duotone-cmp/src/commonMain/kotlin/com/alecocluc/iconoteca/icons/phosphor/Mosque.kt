package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 128f)
                horizontalLineTo(48f)
                curveToRelative(0f, -64f, 80f, -72f, 80f, -104f)
                curveTo(128f, 56f, 208f, 64f, 208f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(23.84f, 23.84f, 0f, false, false, -8f, 1.38f)
                verticalLineTo(128f)
                curveToRelative(0f, -41.78f, -31.07f, -62.46f, -53.76f, -77.56f)
                curveTo(148.16f, 41.06f, 136f, 33f, 136f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                curveToRelative(0f, 9f, -12.16f, 17.06f, -26.24f, 26.44f)
                curveTo(71.07f, 65.54f, 40f, 86.22f, 40f, 128f)
                verticalLineToRelative(1.38f)
                arcTo(24f, 24f, 0f, false, false, 8f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(24f, 24f, 0f, false, false, 224f, 128f)
                close()
                moveTo(40f, 200f)
                horizontalLineTo(24f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(102.63f, 63.76f)
                curveToRelative(9.67f, -6.44f, 19f, -12.68f, 25.37f, -20f)
                curveToRelative(6.34f, 7.35f, 15.7f, 13.59f, 25.37f, 20f)
                curveToRelative(20f, 13.32f, 42.48f, 28.29f, 46.11f, 56.24f)
                horizontalLineToRelative(-143f)
                curveTo(60.15f, 92.05f, 82.6f, 77.08f, 102.63f, 63.76f)
                close()
                moveTo(200f, 200f)
                horizontalLineTo(184f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(120f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(56f)
                verticalLineTo(136f)
                horizontalLineTo(200f)
                close()
                moveToRelative(32f, 0f)
                horizontalLineTo(216f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
