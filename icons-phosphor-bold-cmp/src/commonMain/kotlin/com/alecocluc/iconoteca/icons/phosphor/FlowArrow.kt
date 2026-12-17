package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FlowArrow: ImageVector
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
                moveTo(248.49f, 71.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(211f, 68f)
                horizontalLineTo(192f)
                arcToRelative(77.43f, 77.43f, 0f, false, false, -30f, 7.1f)
                curveToRelative(-14.49f, 6.69f, -32.81f, 21f, -37.81f, 50.92f)
                curveToRelative(-2.69f, 16.17f, -10.58f, 27.4f, -23.43f, 33.39f)
                arcTo(49.4f, 49.4f, 0f, false, true, 90f, 162.93f)
                arcToRelative(44f, 44f, 0f, true, false, 0.53f, 24.28f)
                arcToRelative(74.05f, 74.05f, 0f, false, false, 19.2f, -5.54f)
                curveToRelative(14.52f, -6.45f, 32.91f, -20.66f, 38.09f, -51.7f)
                curveToRelative(2.58f, -15.48f, 10.48f, -26.49f, 23.49f, -32.75f)
                arcTo(55.13f, 55.13f, 0f, false, true, 192f, 92f)
                horizontalLineToRelative(19f)
                lineToRelative(-11.52f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(32f, -32f)
                arcTo(12f, 12f, 0f, false, false, 248.49f, 71.51f)
                close()
                moveTo(48f, 196f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 48f, 196f)
                close()
            }
        }.build()
        return _FlowArrow!!
    }

@Suppress("ObjectPropertyName")
private var _FlowArrow: ImageVector? = null
