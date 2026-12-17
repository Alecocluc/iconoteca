package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsMerge: ImageVector
    get() {
        if (_ArrowsMerge != null) {
            return _ArrowsMerge!!
        }
        _ArrowsMerge = ImageVector.Builder(
            name = "ArrowsMerge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 200f)
                lineToRelative(-32f, 32f)
                lineTo(96f, 200f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(60.69f)
                lineToRelative(-48f, 48f)
                lineToRelative(-48f, -48f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 2.34f, 5.66f)
                lineTo(120f, 163.31f)
                verticalLineTo(192f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 192f)
                horizontalLineTo(136f)
                verticalLineTo(163.31f)
                lineToRelative(53.66f, -53.65f)
                arcTo(8f, 8f, 0f, false, false, 192f, 104f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 184f, 32f)
                close()
                moveTo(128f, 220.69f)
                lineTo(115.31f, 208f)
                horizontalLineToRelative(25.38f)
                close()
            }
        }.build()
        return _ArrowsMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMerge: ImageVector? = null
