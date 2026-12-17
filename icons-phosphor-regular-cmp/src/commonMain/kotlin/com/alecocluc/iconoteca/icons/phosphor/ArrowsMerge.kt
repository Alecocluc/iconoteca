package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsMerge: ImageVector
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
            ) {
                moveTo(192f, 40f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -2.34f, 5.66f)
                lineTo(136f, 163.31f)
                verticalLineToRelative(49.38f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(120f, 212.69f)
                verticalLineTo(163.31f)
                lineTo(66.34f, 109.66f)
                arcTo(8f, 8f, 0f, false, true, 64f, 104f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(48f, 48f)
                lineToRelative(48f, -48f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowsMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMerge: ImageVector? = null
