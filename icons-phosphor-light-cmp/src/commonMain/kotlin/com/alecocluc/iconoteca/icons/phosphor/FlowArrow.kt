package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlowArrow: ImageVector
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
                moveTo(244.24f, 75.76f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(225.51f, 74f)
                horizontalLineTo(192f)
                arcToRelative(72f, 72f, 0f, false, false, -27.51f, 6.55f)
                curveToRelative(-13.18f, 6.08f, -29.84f, 19.08f, -34.41f, 46.46f)
                curveToRelative(-5.84f, 35f, -33f, 41.57f, -44.6f, 42.75f)
                arcToRelative(38f, 38f, 0f, true, false, 0.08f, 12f)
                arcToRelative(69.61f, 69.61f, 0f, false, false, 21.76f, -5.57f)
                curveToRelative(13.17f, -5.86f, 29.86f, -18.8f, 34.6f, -47.21f)
                curveToRelative(7f, -42.26f, 48.34f, -43f, 50.08f, -43f)
                horizontalLineToRelative(33.51f)
                lineToRelative(-21.75f, 21.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(32f, -32f)
                arcTo(6f, 6f, 0f, false, false, 244.24f, 75.76f)
                close()
                moveTo(48f, 202f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 48f, 202f)
                close()
            }
        }.build()
        return _FlowArrow!!
    }

@Suppress("ObjectPropertyName")
private var _FlowArrow: ImageVector? = null
