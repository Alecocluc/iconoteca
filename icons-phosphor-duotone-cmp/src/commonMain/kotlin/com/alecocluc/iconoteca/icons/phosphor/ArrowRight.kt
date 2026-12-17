package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowRight: ImageVector
    get() {
        if (_ArrowRight != null) {
            return _ArrowRight!!
        }
        _ArrowRight = ImageVector.Builder(
            name = "ArrowRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 128f)
                lineToRelative(-72f, 72f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.66f, 122.34f)
                lineToRelative(-72f, -72f)
                arcTo(8f, 8f, 0f, false, false, 136f, 56f)
                verticalLineToRelative(64f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(72f, -72f)
                arcTo(8f, 8f, 0f, false, false, 221.66f, 122.34f)
                close()
                moveTo(152f, 180.69f)
                verticalLineTo(75.31f)
                lineTo(204.69f, 128f)
                close()
            }
        }.build()
        return _ArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight: ImageVector? = null
