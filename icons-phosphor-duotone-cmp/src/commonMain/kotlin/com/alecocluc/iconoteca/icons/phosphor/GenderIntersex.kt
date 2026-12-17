package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GenderIntersex: ImageVector
    get() {
        if (_GenderIntersex != null) {
            return _GenderIntersex!!
        }
        _GenderIntersex = ImageVector.Builder(
            name = "GenderIntersex",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, -56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 176f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 24f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(20.69f)
                lineTo(163.54f, 65.15f)
                arcTo(64f, 64f, 0f, true, false, 112f, 175.48f)
                verticalLineTo(192f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(208f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(128f)
                verticalLineTo(175.48f)
                arcToRelative(63.92f, 63.92f, 0f, false, false, 45.84f, -98f)
                lineTo(200f, 51.31f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 208f, 24f)
                close()
                moveTo(120f, 160f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 120f, 160f)
                close()
            }
        }.build()
        return _GenderIntersex!!
    }

@Suppress("ObjectPropertyName")
private var _GenderIntersex: ImageVector? = null
