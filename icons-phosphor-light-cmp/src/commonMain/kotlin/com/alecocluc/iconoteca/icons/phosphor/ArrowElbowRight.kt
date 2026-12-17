package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowRight: ImageVector
    get() {
        if (_ArrowElbowRight != null) {
            return _ArrowElbowRight!!
        }
        _ArrowElbowRight = ImageVector.Builder(
            name = "ArrowElbowRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(94.48f)
                lineTo(124.24f, 196.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-96f, -96f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(120f, 183.51f)
                lineTo(217.52f, 86f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(72f)
                arcTo(6f, 6f, 0f, false, true, 238f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRight: ImageVector? = null
