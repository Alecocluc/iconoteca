package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BoxesPacking: ImageVector
    get() {
        if (_BoxesPacking != null) {
            return _BoxesPacking!!
        }
        _BoxesPacking = ImageVector.Builder(
            name = "BoxesPacking",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 0f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, 56f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -56f)
                lineToRelative(80f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 416f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-108.8f, 0f)
                curveToRelative(8.2f, -14.1f, 12.8f, -30.5f, 12.8f, -48f)
                lineToRelative(0f, -160f)
                curveToRelative(10f, -13.4f, 16f, -30f, 16f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                lineToRelative(-176f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
                moveTo(32f, 336f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(80f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -128f)
                close()
                moveTo(48f, 192f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(48f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _BoxesPacking!!
    }

@Suppress("ObjectPropertyName")
private var _BoxesPacking: ImageVector? = null
