package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AndroidLogo: ImageVector
    get() {
        if (_AndroidLogo != null) {
            return _AndroidLogo!!
        }
        _AndroidLogo = ImageVector.Builder(
            name = "AndroidLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 168f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(169.13f)
                curveTo(24f, 111.65f, 70.15f, 64.2f, 127.63f, 64f)
                arcTo(104f, 104f, 0f, false, true, 232f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 156f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 156f)
                close()
                moveTo(92f, 144f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 92f, 144f)
                close()
                moveToRelative(148f, 24f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(169.13f)
                arcTo(113.38f, 113.38f, 0f, false, true, 51.4f, 86.72f)
                lineTo(26.34f, 61.66f)
                arcTo(8f, 8f, 0f, false, true, 37.66f, 50.34f)
                lineTo(63.82f, 76.5f)
                arcToRelative(111.4f, 111.4f, 0f, false, true, 128.55f, -0.18f)
                lineToRelative(26f, -26f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(204.82f, 86.5f)
                curveToRelative(0.75f, 0.71f, 1.5f, 1.43f, 2.24f, 2.17f)
                arcTo(111.25f, 111.25f, 0f, false, true, 240f, 168f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(96f, 96f, 0f, false, false, -96f, -96f)
                horizontalLineToRelative(-0.34f)
                curveTo(74.91f, 72.18f, 32f, 115.75f, 32f, 169.13f)
                verticalLineTo(192f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _AndroidLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidLogo: ImageVector? = null
