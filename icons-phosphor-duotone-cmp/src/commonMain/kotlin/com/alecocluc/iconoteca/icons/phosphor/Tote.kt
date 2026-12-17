package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tote: ImageVector
    get() {
        if (_Tote != null) {
            return _Tote!!
        }
        _Tote = ImageVector.Builder(
            name = "Tote",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(231.94f, 80.93f)
                lineToRelative(-14.25f, 120f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, -8f, 7.07f)
                horizontalLineTo(46.33f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, -8f, -7.07f)
                lineToRelative(-14.25f, -120f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8.93f)
                horizontalLineTo(223.92f)
                arcTo(8f, 8f, 0f, false, true, 231.94f, 80.93f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 69.4f)
                arcTo(16.13f, 16.13f, 0f, false, false, 223.92f, 64f)
                horizontalLineTo(176f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                horizontalLineTo(32.08f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, -12f, 5.4f)
                arcToRelative(16f, 16f, 0f, false, false, -3.92f, 12.48f)
                lineToRelative(14.26f, 120f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 14.12f)
                horizontalLineTo(209.67f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -14.12f)
                lineToRelative(14.26f, -120f)
                arcTo(16f, 16f, 0f, false, false, 236f, 69.4f)
                close()
                moveTo(128f, 32f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                horizontalLineTo(96f)
                arcTo(32f, 32f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(81.76f, 168f)
                arcToRelative(0.13f, 0.13f, 0f, false, true, -0.09f, 0f)
                horizontalLineTo(46.25f)
                lineTo(32.08f, 80f)
                horizontalLineTo(80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _Tote!!
    }

@Suppress("ObjectPropertyName")
private var _Tote: ImageVector? = null
