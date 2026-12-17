package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Siren: ImageVector
    get() {
        if (_Siren != null) {
            return _Siren!!
        }
        _Siren = ImageVector.Builder(
            name = "Siren",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124f, 16f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(76f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(8f, -8f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-8f, 8f)
                arcTo(4f, 4f, 0f, false, false, 200f, 44f)
                close()
                moveTo(53.17f, 42.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineToRelative(-8f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
                moveToRelative(83.49f, 33.22f)
                arcToRelative(4f, 4f, 0f, false, false, -1.32f, 7.9f)
                curveTo(156.24f, 87.45f, 172f, 106.39f, 172f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                curveTo(180f, 102.53f, 161.37f, 80.2f, 136.66f, 76.05f)
                close()
                moveTo(228f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(4f)
                verticalLineTo(128f)
                arcToRelative(84f, 84f, 0f, false, true, 84f, -84f)
                horizontalLineToRelative(0.64f)
                curveToRelative(46f, 0.34f, 83.36f, 38.47f, 83.36f, 85f)
                verticalLineToRelative(35f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 228f, 176f)
                close()
                moveTo(52f, 164f)
                horizontalLineTo(204f)
                verticalLineTo(129f)
                curveToRelative(0f, -42.15f, -33.83f, -76.69f, -75.42f, -77f)
                arcTo(76f, 76f, 0f, false, false, 52f, 128f)
                close()
                moveToRelative(168f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null
