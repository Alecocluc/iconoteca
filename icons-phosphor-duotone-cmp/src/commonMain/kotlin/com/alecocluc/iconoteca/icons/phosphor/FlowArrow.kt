package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FlowArrow: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 176f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 80f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.66f, 74.34f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(220.69f, 72f)
                horizontalLineTo(192f)
                arcToRelative(74.49f, 74.49f, 0f, false, false, -28.35f, 6.73f)
                curveToRelative(-13.62f, 6.29f, -30.83f, 19.71f, -35.54f, 48f)
                curveToRelative(-5.32f, 31.93f, -29.1f, 39.22f, -41f, 40.86f)
                arcToRelative(40f, 40f, 0f, true, false, 0.18f, 16.06f)
                arcTo(71.65f, 71.65f, 0f, false, false, 108.13f, 178f)
                curveTo(121.75f, 172f, 139f, 158.6f, 143.89f, 129.31f)
                curveTo(150.65f, 88.77f, 190.34f, 88f, 192f, 88f)
                horizontalLineToRelative(28.69f)
                lineToRelative(-18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 245.66f, 74.34f)
                close()
                moveTo(48f, 200f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 48f, 200f)
                close()
            }
        }.build()
        return _FlowArrow!!
    }

@Suppress("ObjectPropertyName")
private var _FlowArrow: ImageVector? = null
