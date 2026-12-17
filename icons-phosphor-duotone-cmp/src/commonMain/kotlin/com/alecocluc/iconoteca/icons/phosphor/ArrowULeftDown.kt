package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowULeftDown: ImageVector
    get() {
        if (_ArrowULeftDown != null) {
            return _ArrowULeftDown!!
        }
        _ArrowULeftDown = ImageVector.Builder(
            name = "ArrowULeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 176f)
                lineTo(88f, 224f)
                lineTo(40f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 24f)
                arcTo(64.07f, 64.07f, 0f, false, false, 80f, 88f)
                verticalLineToRelative(80f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 136f, 168f)
                horizontalLineTo(96f)
                verticalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(64.07f, 64.07f, 0f, false, false, 144f, 24f)
                close()
                moveTo(88f, 212.69f)
                lineTo(59.31f, 184f)
                horizontalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowULeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftDown: ImageVector? = null
