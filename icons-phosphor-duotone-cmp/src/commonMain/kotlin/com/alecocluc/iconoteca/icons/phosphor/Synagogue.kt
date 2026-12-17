package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 80f)
                verticalLineToRelative(32f)
                horizontalLineTo(184f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, true, 216f, 80f)
                close()
                moveTo(72f, 80f)
                arcTo(16f, 16f, 0f, false, false, 56f, 64f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, false, 40f, 80f)
                verticalLineToRelative(32f)
                horizontalLineTo(72f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(40f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(40f)
                verticalLineTo(136f)
                lineToRelative(-56f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 57.38f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(57.38f)
                arcTo(24f, 24f, 0f, false, false, 176f, 80f)
                verticalLineToRelative(42.21f)
                lineTo(136f, 99.36f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(99.36f)
                lineTo(80f, 122.21f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 64f, 57.38f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(57.38f)
                arcTo(24f, 24f, 0f, false, false, 32f, 80f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 208f, 57.38f)
                close()
                moveTo(200f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(192f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 200f, 72f)
                close()
                moveTo(56f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 56f, 72f)
                close()
                moveToRelative(-8f, 48f)
                horizontalLineTo(64f)
                verticalLineToRelative(88f)
                horizontalLineTo(48f)
                close()
                moveToRelative(80f, 32f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(32f)
                horizontalLineTo(80f)
                verticalLineTo(140.64f)
                lineToRelative(48f, -27.43f)
                lineToRelative(48f, 27.43f)
                verticalLineTo(208f)
                horizontalLineTo(152f)
                verticalLineTo(176f)
                arcTo(24f, 24f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(64f, 56f)
                verticalLineTo(120f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(88f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
