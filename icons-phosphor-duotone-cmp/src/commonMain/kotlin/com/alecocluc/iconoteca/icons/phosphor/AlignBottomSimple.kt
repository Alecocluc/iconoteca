package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AlignBottomSimple: ImageVector
    get() {
        if (_AlignBottomSimple != null) {
            return _AlignBottomSimple!!
        }
        _AlignBottomSimple = ImageVector.Builder(
            name = "AlignBottomSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 40f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 232f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 232f)
                close()
                moveTo(80f, 192f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 96f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 80f, 192f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(64f)
                verticalLineTo(40f)
                horizontalLineTo(96f)
                close()
            }
        }.build()
        return _AlignBottomSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottomSimple: ImageVector? = null
