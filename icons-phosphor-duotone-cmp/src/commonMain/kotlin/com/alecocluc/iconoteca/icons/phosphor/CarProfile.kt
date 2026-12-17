package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CarProfile: ImageVector
    get() {
        if (_CarProfile != null) {
            return _CarProfile!!
        }
        _CarProfile = ImageVector.Builder(
            name = "CarProfile",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 176f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 88f, 176f)
                close()
                moveToRelative(104f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 192f, 152f)
                close()
                moveTo(162.34f, 74.34f)
                arcTo(8f, 8f, 0f, false, false, 156.69f, 72f)
                horizontalLineTo(44.28f)
                arcToRelative(8f, 8f, 0f, false, false, -6.66f, 3.56f)
                lineTo(8f, 120f)
                horizontalLineTo(208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 112f)
                horizontalLineTo(211.31f)
                lineTo(168f, 68.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 156.69f, 64f)
                horizontalLineTo(44.28f)
                arcTo(16f, 16f, 0f, false, false, 31f, 71.12f)
                lineTo(1.34f, 115.56f)
                arcTo(8.07f, 8.07f, 0f, false, false, 0f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(33f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(66f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(17f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(128f)
                arcTo(16f, 16f, 0f, false, false, 240f, 112f)
                close()
                moveTo(44.28f, 80f)
                horizontalLineTo(156.69f)
                lineToRelative(32f, 32f)
                horizontalLineTo(23f)
                close()
                moveTo(64f, 192f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 64f, 192f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 192f)
                close()
                moveToRelative(48f, -24f)
                horizontalLineTo(223f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(95f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(16f)
                verticalLineTo(128f)
                horizontalLineTo(240f)
                close()
            }
        }.build()
        return _CarProfile!!
    }

@Suppress("ObjectPropertyName")
private var _CarProfile: ImageVector? = null
