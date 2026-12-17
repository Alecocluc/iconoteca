package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tram: ImageVector
    get() {
        if (_Tram != null) {
            return _Tram!!
        }
        _Tram = ImageVector.Builder(
            name = "Tram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 50f)
                horizontalLineTo(134f)
                verticalLineTo(22f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(34f)
                verticalLineTo(50f)
                horizontalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 42f, 80f)
                verticalLineTo(184f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineTo(84f)
                lineTo(67.2f, 236.4f)
                arcToRelative(6f, 6f, 0f, true, false, 9.6f, 7.2f)
                lineTo(99f, 214f)
                horizontalLineToRelative(58f)
                lineToRelative(22.2f, 29.6f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.2f)
                lineTo(172f, 214f)
                horizontalLineToRelative(12f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(80f)
                arcTo(30f, 30f, 0f, false, false, 184f, 50f)
                close()
                moveTo(72f, 62f)
                horizontalLineTo(184f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(42f)
                horizontalLineTo(54f)
                verticalLineTo(80f)
                arcTo(18f, 18f, 0f, false, true, 72f, 62f)
                close()
                moveTo(184f, 202f)
                horizontalLineTo(72f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(134f)
                horizontalLineTo(202f)
                verticalLineToRelative(50f)
                arcTo(18f, 18f, 0f, false, true, 184f, 202f)
                close()
                moveTo(94f, 172f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 94f, 172f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 182f, 172f)
                close()
            }
        }.build()
        return _Tram!!
    }

@Suppress("ObjectPropertyName")
private var _Tram: ImageVector? = null
