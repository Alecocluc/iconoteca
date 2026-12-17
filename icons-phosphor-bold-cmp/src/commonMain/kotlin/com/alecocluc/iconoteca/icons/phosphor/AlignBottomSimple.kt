package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignBottomSimple: ImageVector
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
                moveTo(212f, 232f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 232f)
                close()
                moveTo(76f, 184f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 96f, 20f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                arcTo(20f, 20f, 0f, false, true, 76f, 184f)
                close()
                moveToRelative(24f, -4f)
                horizontalLineToRelative(56f)
                verticalLineTo(44f)
                horizontalLineTo(100f)
                close()
            }
        }.build()
        return _AlignBottomSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottomSimple: ImageVector? = null
