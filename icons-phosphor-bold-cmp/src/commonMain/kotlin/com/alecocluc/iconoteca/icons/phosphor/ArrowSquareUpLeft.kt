package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareUpLeft: ImageVector
    get() {
        if (_ArrowSquareUpLeft != null) {
            return _ArrowSquareUpLeft!!
        }
        _ArrowSquareUpLeft = ImageVector.Builder(
            name = "ArrowSquareUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(84f, 144f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 96f, 84f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(125f)
                lineToRelative(43.52f, 43.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(108f, 125f)
                verticalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _ArrowSquareUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareUpLeft: ImageVector? = null
