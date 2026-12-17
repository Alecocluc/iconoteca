package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowLeftDown: ImageVector
    get() {
        if (_ArrowElbowLeftDown != null) {
            return _ArrowElbowLeftDown!!
        }
        _ArrowElbowLeftDown = ImageVector.Builder(
            name = "ArrowElbowLeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 160f)
                lineTo(80f, 208f)
                lineTo(32f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 56f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 128f, 152f)
                horizontalLineTo(88f)
                verticalLineTo(72f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(80f, 196.69f)
                lineTo(51.31f, 168f)
                horizontalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowElbowLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftDown: ImageVector? = null
