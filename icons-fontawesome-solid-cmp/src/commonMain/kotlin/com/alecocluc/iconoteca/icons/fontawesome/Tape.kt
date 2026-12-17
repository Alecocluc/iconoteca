package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tape: ImageVector
    get() {
        if (_Tape != null) {
            return _Tape!!
        }
        _Tape = ImageVector.Builder(
            name = "Tape",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(412.8f, 416f)
                curveToRelative(41.5f, -40.7f, 67.2f, -97.3f, 67.2f, -160f)
                curveToRelative(0f, -123.7f, -100.3f, -224f, -224f, -224f)
                reflectiveCurveTo(32f, 132.3f, 32f, 256f)
                reflectiveCurveTo(132.3f, 480f, 256f, 480f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-131.2f, 0f)
                close()
                moveTo(256f, 160f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
                moveToRelative(48f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
            }
        }.build()
        return _Tape!!
    }

@Suppress("ObjectPropertyName")
private var _Tape: ImageVector? = null
