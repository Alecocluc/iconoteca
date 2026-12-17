package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CoatHanger: ImageVector
    get() {
        if (_CoatHanger != null) {
            return _CoatHanger!!
        }
        _CoatHanger = ImageVector.Builder(
            name = "CoatHanger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 192f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -4.8f, -14.4f)
                lineTo(128f, 96f)
                lineToRelative(108.79f, 81.6f)
                arcTo(8f, 8f, 0f, false, true, 232f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.57f, 171.2f)
                lineTo(141.33f, 96f)
                lineToRelative(23.46f, -17.6f)
                arcTo(8f, 8f, 0f, false, false, 168f, 72f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, 47.69f, -3.78f)
                lineTo(123.34f, 89.49f)
                lineToRelative(-0.28f, 0.22f)
                lineTo(14.43f, 171.2f)
                arcTo(16f, 16f, 0f, false, false, 24f, 200f)
                horizontalLineTo(232f)
                arcToRelative(16f, 16f, 0f, false, false, 9.6f, -28.8f)
                close()
                moveTo(232f, 184f)
                horizontalLineTo(24f)
                lineToRelative(104f, -78f)
                lineToRelative(104f, 78f)
                close()
            }
        }.build()
        return _CoatHanger!!
    }

@Suppress("ObjectPropertyName")
private var _CoatHanger: ImageVector? = null
