package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Siren: ImageVector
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
                moveTo(116f, 20f)
                verticalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(84f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineToRelative(8f, -8f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineToRelative(-8f, 8f)
                arcTo(12f, 12f, 0f, false, false, 200f, 56f)
                close()
                moveTo(47.51f, 52.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineToRelative(-8f, -8f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                close()
                moveTo(236f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, true, 16f, -19.6f)
                verticalLineTo(140f)
                arcToRelative(92f, 92f, 0f, false, true, 92f, -92f)
                horizontalLineToRelative(0.71f)
                curveTo(179f, 48.38f, 220f, 90.1f, 220f, 141f)
                verticalLineToRelative(15.4f)
                arcTo(20f, 20f, 0f, false, true, 236f, 176f)
                close()
                moveTo(60f, 140f)
                verticalLineToRelative(16f)
                horizontalLineTo(196f)
                verticalLineTo(141f)
                curveToRelative(0f, -37.77f, -30.27f, -68.72f, -67.48f, -69f)
                horizontalLineTo(128f)
                arcToRelative(68f, 68f, 0f, false, false, -68f, 68f)
                close()
                moveToRelative(152f, 40f)
                horizontalLineTo(44f)
                verticalLineToRelative(16f)
                horizontalLineTo(212f)
                close()
                moveToRelative(-75.6f, -66.72f)
                arcToRelative(28f, 28f, 0f, false, true, 18.32f, 18.32f)
                arcToRelative(12f, 12f, 0f, false, false, 22.9f, -7.2f)
                arcToRelative(52f, 52f, 0f, false, false, -34f, -34f)
                arcToRelative(12f, 12f, 0f, false, false, -7.2f, 22.9f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null
