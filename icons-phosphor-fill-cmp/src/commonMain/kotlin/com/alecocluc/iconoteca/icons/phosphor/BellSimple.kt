package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BellSimple: ImageVector
    get() {
        if (_BellSimple != null) {
            return _BellSimple!!
        }
        _BellSimple = ImageVector.Builder(
            name = "BellSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 224f)
                close()
                moveToRelative(53.81f, -48.06f)
                curveTo(216.25f, 166.38f, 208f, 139.33f, 208f, 104f)
                arcToRelative(80f, 80f, 0f, true, false, -160f, 0f)
                curveToRelative(0f, 35.34f, -8.26f, 62.38f, -13.81f, 71.94f)
                arcTo(16f, 16f, 0f, false, false, 48f, 200f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 13.8f, -24.06f)
                close()
            }
        }.build()
        return _BellSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimple: ImageVector? = null
