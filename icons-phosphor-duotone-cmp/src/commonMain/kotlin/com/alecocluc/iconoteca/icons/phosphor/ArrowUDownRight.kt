package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUDownRight: ImageVector
    get() {
        if (_ArrowUDownRight != null) {
            return _ArrowUDownRight!!
        }
        _ArrowUDownRight = ImageVector.Builder(
            name = "ArrowUDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 168f)
                lineToRelative(-48f, 48f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 162.34f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 168f, 120f)
                verticalLineToRelative(40f)
                horizontalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, 128f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 162.34f)
                close()
                moveTo(184f, 196.69f)
                verticalLineTo(139.31f)
                lineTo(212.69f, 168f)
                close()
            }
        }.build()
        return _ArrowUDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownRight: ImageVector? = null
