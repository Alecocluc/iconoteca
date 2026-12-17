package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 136f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 136f)
                close()
                moveToRelative(48f, -72f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 128f, 64f)
                close()
                moveToRelative(72f, 80f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 200f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 105f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(65f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 62f)
                verticalLineToRelative(49f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(167f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -62f)
                close()
                moveToRelative(-8f, 47f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 56f, 152f)
                close()
                moveToRelative(80f, -95f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(57f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 62f)
                verticalLineToRelative(97f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(119f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -62f)
                close()
                moveToRelative(-8f, 47f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 104f)
                close()
                moveToRelative(104f, 64f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -24f, -31f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(97f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 62f)
                verticalLineToRelative(17f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(199f)
                arcTo(32.06f, 32.06f, 0f, false, false, 232f, 168f)
                close()
                moveToRelative(-32f, 16f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 184f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
