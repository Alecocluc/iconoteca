package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineDownRight: ImageVector
    get() {
        if (_ArrowLineDownRight != null) {
            return _ArrowLineDownRight!!
        }
        _ArrowLineDownRight = ImageVector.Builder(
            name = "ArrowLineDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 40f)
                close()
                moveTo(192f, 92f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(67f)
                lineTo(88.49f, 79.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(163f, 188f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 192f, 92f)
                close()
            }
        }.build()
        return _ArrowLineDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownRight: ImageVector? = null
