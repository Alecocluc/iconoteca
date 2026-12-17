package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlowArrow: ImageVector
    get() {
        if (_FlowArrow != null) {
            return _FlowArrow!!
        }
        _FlowArrow = ImageVector.Builder(
            name = "FlowArrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.83f, 77.17f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(230.34f, 76f)
                horizontalLineTo(192f)
                arcToRelative(69.84f, 69.84f, 0f, false, false, -26.68f, 6.37f)
                curveToRelative(-12.73f, 5.88f, -28.85f, 18.45f, -33.27f, 45f)
                curveToRelative(-6.41f, 38.49f, -37.53f, 43.87f, -48.29f, 44.57f)
                arcToRelative(36f, 36f, 0f, true, false, 0f, 8f)
                arcToRelative(67.53f, 67.53f, 0f, false, false, 22.71f, -5.54f)
                curveToRelative(12.73f, -5.65f, 28.86f, -18.17f, 33.45f, -45.71f)
                curveTo(147.28f, 84.67f, 190.18f, 84f, 192f, 84f)
                horizontalLineToRelative(38.34f)
                lineToRelative(-25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(4f, 4f, 0f, false, false, 242.83f, 77.17f)
                close()
                moveTo(48f, 204f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 48f, 204f)
                close()
            }
        }.build()
        return _FlowArrow!!
    }

@Suppress("ObjectPropertyName")
private var _FlowArrow: ImageVector? = null
