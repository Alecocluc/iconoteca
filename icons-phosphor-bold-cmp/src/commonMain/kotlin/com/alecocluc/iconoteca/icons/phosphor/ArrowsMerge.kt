package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsMerge: ImageVector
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
                moveTo(196f, 40f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -3.51f, 8.49f)
                lineTo(140f, 165f)
                verticalLineTo(203f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 203f)
                verticalLineTo(165f)
                lineTo(63.51f, 112.49f)
                arcTo(12f, 12f, 0f, false, true, 60f, 104f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(99f)
                lineToRelative(44f, 44f)
                lineToRelative(44f, -44f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowsMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMerge: ImageVector? = null
