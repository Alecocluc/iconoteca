package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineUpLeft: ImageVector
    get() {
        if (_ArrowLineUpLeft != null) {
            return _ArrowLineUpLeft!!
        }
        _ArrowLineUpLeft = ImageVector.Builder(
            name = "ArrowLineUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 216f)
                close()
                moveTo(64f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(85f)
                lineToRelative(91.51f, 91.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(93f, 68f)
                horizontalLineToRelative(67f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 56f)
                verticalLineToRelative(96f)
                arcTo(12f, 12f, 0f, false, false, 64f, 164f)
                close()
            }
        }.build()
        return _ArrowLineUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpLeft: ImageVector? = null
