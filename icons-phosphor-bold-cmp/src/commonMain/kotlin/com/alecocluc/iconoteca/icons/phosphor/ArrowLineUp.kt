package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineUp: ImageVector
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
            ) {
                moveTo(208.49f, 143.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(140f, 109f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(109f)
                lineTo(64.49f, 160.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                close()
                moveTo(216f, 28f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ArrowLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUp: ImageVector? = null
