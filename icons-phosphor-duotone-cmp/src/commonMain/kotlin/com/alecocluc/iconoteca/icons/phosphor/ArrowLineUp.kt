package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineUp: ImageVector
    get() {
        if (_ArrowLineUp != null) {
            return _ArrowLineUp!!
        }
        _ArrowLineUp = ImageVector.Builder(
            name = "ArrowLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 144f)
                horizontalLineTo(56f)
                lineToRelative(72f, -72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.66f, 66.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-72f, 72f)
                arcTo(8f, 8f, 0f, false, false, 56f, 152f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(75.31f, 136f)
                lineTo(128f, 83.31f)
                lineTo(180.69f, 136f)
                close()
                moveTo(224f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 40f)
                close()
            }
        }.build()
        return _ArrowLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUp: ImageVector? = null
