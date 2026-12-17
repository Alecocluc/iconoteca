package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BellSimpleZ: ImageVector
    get() {
        if (_BellSimpleZ != null) {
            return _BellSimpleZ!!
        }
        _BellSimpleZ = ImageVector.Builder(
            name = "BellSimpleZ",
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
                moveToRelative(53.85f, -32f)
                arcTo(15.8f, 15.8f, 0f, false, true, 208f, 200f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -13.8f, -24.06f)
                curveTo(39.75f, 166.38f, 48f, 139.34f, 48f, 104f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                curveToRelative(0f, 35.33f, 8.26f, 62.38f, 13.81f, 71.94f)
                arcTo(15.89f, 15.89f, 0f, false, true, 221.84f, 192f)
                close()
                moveTo(152f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(127f)
                lineToRelative(23.7f, -35.56f)
                arcTo(8f, 8f, 0f, false, false, 144f, 88f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(17.05f)
                lineToRelative(-23.7f, 35.56f)
                arcTo(8f, 8f, 0f, false, false, 112f, 152f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, false, 152f, 144f)
                close()
            }
        }.build()
        return _BellSimpleZ!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleZ: ImageVector? = null
