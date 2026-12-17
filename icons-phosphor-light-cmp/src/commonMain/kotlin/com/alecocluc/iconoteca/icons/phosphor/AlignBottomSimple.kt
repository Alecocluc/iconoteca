package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignBottomSimple: ImageVector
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
            ) {
                moveTo(206f, 232f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 232f)
                close()
                moveTo(82f, 192f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 96f, 26f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(96f)
                arcTo(14f, 14f, 0f, false, true, 82f, 192f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
        }.build()
        return _AlignBottomSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottomSimple: ImageVector? = null
