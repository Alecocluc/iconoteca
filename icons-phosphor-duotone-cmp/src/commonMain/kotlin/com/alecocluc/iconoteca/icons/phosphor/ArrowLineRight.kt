package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineRight: ImageVector
    get() {
        if (_ArrowLineRight != null) {
            return _ArrowLineRight!!
        }
        _ArrowLineRight = ImageVector.Builder(
            name = "ArrowLineRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 128f)
                lineToRelative(-72f, 72f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117.66f, 50.34f)
                arcTo(8f, 8f, 0f, false, false, 104f, 56f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(72f, -72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                close()
                moveTo(120f, 180.69f)
                verticalLineTo(75.31f)
                lineTo(172.69f, 128f)
                close()
                moveTo(224f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowLineRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineRight: ImageVector? = null
