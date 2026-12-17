package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AlignBottomSimple: ImageVector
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
                moveTo(204f, 232f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 232f)
                close()
                moveTo(84f, 192f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 96f, 28f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 192f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
            }
        }.build()
        return _AlignBottomSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottomSimple: ImageVector? = null
