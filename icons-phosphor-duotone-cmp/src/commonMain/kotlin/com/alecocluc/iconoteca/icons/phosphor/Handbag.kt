package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Handbag: ImageVector
    get() {
        if (_Handbag != null) {
            return _Handbag!!
        }
        _Handbag = ImageVector.Builder(
            name = "Handbag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(223.92f, 208f)
                horizontalLineTo(32.08f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8.93f)
                lineToRelative(14.25f, -120f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, 8f, -7.07f)
                horizontalLineTo(209.67f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, 8f, 7.07f)
                lineToRelative(14.25f, 120f)
                arcTo(8f, 8f, 0f, false, true, 223.92f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.89f, 198.12f)
                lineToRelative(-14.26f, -120f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -14.12f)
                horizontalLineTo(176f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                horizontalLineTo(46.33f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 14.12f)
                lineToRelative(-14.26f, 120f)
                arcTo(16f, 16f, 0f, false, false, 20f, 210.6f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, 12f, 5.4f)
                horizontalLineTo(223.92f)
                arcTo(16.13f, 16.13f, 0f, false, false, 236f, 210.6f)
                arcTo(16f, 16f, 0f, false, false, 239.89f, 198.12f)
                close()
                moveTo(128f, 32f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                horizontalLineTo(96f)
                arcTo(32f, 32f, 0f, false, true, 128f, 32f)
                close()
                moveTo(32f, 200f)
                lineTo(46.33f, 80f)
                horizontalLineTo(80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(33.75f)
                lineToRelative(14.17f, 120f)
                close()
            }
        }.build()
        return _Handbag!!
    }

@Suppress("ObjectPropertyName")
private var _Handbag: ImageVector? = null
