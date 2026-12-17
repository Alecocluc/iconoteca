package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Siren: ImageVector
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
                moveTo(122f, 16f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(78f, 30f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineToRelative(8f, -8f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, -8.48f)
                lineToRelative(-8f, 8f)
                arcTo(6f, 6f, 0f, false, false, 200f, 46f)
                close()
                moveTo(51.76f, 44.24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-8f, -8f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
                moveTo(137f, 74.08f)
                arcToRelative(6f, 6f, 0f, true, false, -2f, 11.84f)
                curveToRelative(20f, 3.34f, 35f, 21.44f, 35f, 42.08f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                curveTo(182f, 101.57f, 162.65f, 78.39f, 137f, 74.08f)
                close()
                moveTo(230f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineToRelative(2f)
                verticalLineTo(128f)
                arcToRelative(86f, 86f, 0f, false, true, 86f, -86f)
                horizontalLineToRelative(0.65f)
                curveToRelative(47.06f, 0.35f, 85.35f, 39.38f, 85.35f, 87f)
                verticalLineToRelative(33f)
                horizontalLineToRelative(2f)
                arcTo(14f, 14f, 0f, false, true, 230f, 176f)
                close()
                moveTo(54f, 162f)
                horizontalLineTo(202f)
                verticalLineTo(129f)
                curveToRelative(0f, -41f, -32.94f, -74.7f, -73.44f, -75f)
                horizontalLineTo(128f)
                arcToRelative(74f, 74f, 0f, false, false, -74f, 74f)
                close()
                moveToRelative(164f, 14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(24f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null
