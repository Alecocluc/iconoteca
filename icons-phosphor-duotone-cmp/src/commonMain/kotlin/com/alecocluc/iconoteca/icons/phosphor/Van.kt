package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Van: ImageVector
    get() {
        if (_Van != null) {
            return _Van!!
        }
        _Van = ImageVector.Builder(
            name = "Van",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 120f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                horizontalLineTo(104f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254.07f, 114.79f)
                lineTo(208.53f, 61.73f)
                arcTo(16f, 16f, 0f, false, false, 196.26f, 56f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(49f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(50f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(17f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 254.07f, 114.79f)
                close()
                moveTo(230.59f, 112f)
                horizontalLineTo(176f)
                verticalLineTo(72f)
                horizontalLineToRelative(20.26f)
                close()
                moveTo(104f, 112f)
                verticalLineTo(72f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                close()
                moveTo(88f, 72f)
                verticalLineToRelative(40f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                close()
                moveTo(80f, 208f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 208f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 208f)
                close()
                moveToRelative(31f, -24f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(111f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(32f)
                verticalLineTo(128f)
                horizontalLineTo(240f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _Van!!
    }

@Suppress("ObjectPropertyName")
private var _Van: ImageVector? = null
