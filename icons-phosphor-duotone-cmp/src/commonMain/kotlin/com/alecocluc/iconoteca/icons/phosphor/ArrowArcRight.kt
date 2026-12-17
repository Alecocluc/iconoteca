package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowArcRight: ImageVector
    get() {
        if (_ArrowArcRight != null) {
            return _ArrowArcRight!!
        }
        _ArrowArcRight = ImageVector.Builder(
            name = "ArrowArcRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 88f)
                verticalLineToRelative(64f)
                horizontalLineTo(168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.06f, 80.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-26.48f, 26.49f)
                arcTo(104f, 104f, 0f, false, false, 24f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(88f, 88f, 0f, false, true, 148.53f, -63.84f)
                lineToRelative(-26.19f, 26.18f)
                arcTo(8f, 8f, 0f, false, false, 168f, 160f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 235.06f, 80.61f)
                close()
                moveTo(224f, 144f)
                horizontalLineTo(187.31f)
                lineTo(224f, 107.31f)
                close()
            }
        }.build()
        return _ArrowArcRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcRight: ImageVector? = null
