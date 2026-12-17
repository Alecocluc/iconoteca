package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FlowArrow: ImageVector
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
                moveTo(245.66f, 85.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(220.69f, 88f)
                horizontalLineTo(192f)
                curveToRelative(-1.66f, 0f, -41.35f, 0.77f, -48.11f, 41.31f)
                curveTo(139f, 158.6f, 121.75f, 172f, 108.13f, 178f)
                arcToRelative(71.12f, 71.12f, 0f, false, true, -27.49f, 6f)
                horizontalLineTo(79f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -16f)
                horizontalLineToRelative(1.33f)
                curveToRelative(1.62f, 0f, 40.77f, 0.81f, 47.79f, -41.32f)
                curveTo(132.82f, 98.44f, 150f, 85f, 163.65f, 78.73f)
                arcTo(74.49f, 74.49f, 0f, false, true, 192f, 72f)
                horizontalLineToRelative(28.69f)
                lineTo(202.34f, 53.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 245.66f, 85.66f)
                close()
            }
        }.build()
        return _FlowArrow!!
    }

@Suppress("ObjectPropertyName")
private var _FlowArrow: ImageVector? = null
