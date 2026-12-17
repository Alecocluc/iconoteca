package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Skull: ImageVector
    get() {
        if (_Skull != null) {
            return _Skull!!
        }
        _Skull = ImageVector.Builder(
            name = "Skull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 108f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 92f, 108f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 92f, 148f)
                close()
                moveToRelative(72f, -40f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 108f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 164f, 148f)
                close()
                moveTo(128f, 20f)
                curveTo(72.86f, 20f, 28f, 63.07f, 28f, 116f)
                curveToRelative(0f, 33.43f, 18.33f, 64.64f, 48f, 82f)
                verticalLineToRelative(18f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(198f)
                curveToRelative(29.67f, -17.38f, 48f, -48.59f, 48f, -82f)
                curveTo(228f, 63.07f, 183.14f, 20f, 128f, 20f)
                close()
                moveToRelative(46.06f, 172.19f)
                arcToRelative(4f, 4f, 0f, false, false, -2.06f, 3.5f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(148f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(116f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(195.69f)
                arcToRelative(4f, 4f, 0f, false, false, -2.06f, -3.5f)
                curveTo(53.6f, 176.48f, 36f, 147.29f, 36f, 116f)
                curveToRelative(0f, -48.52f, 41.27f, -88f, 92f, -88f)
                reflectiveCurveToRelative(92f, 39.48f, 92f, 88f)
                curveTo(220f, 147.29f, 202.4f, 176.48f, 174.06f, 192.19f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
