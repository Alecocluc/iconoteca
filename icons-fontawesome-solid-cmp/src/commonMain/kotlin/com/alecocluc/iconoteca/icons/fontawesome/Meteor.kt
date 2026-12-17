package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Meteor: ImageVector
    get() {
        if (_Meteor != null) {
            return _Meteor!!
        }
        _Meteor = ImageVector.Builder(
            name = "Meteor",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(493.7f, 0.9f)
                lineToRelative(-194.2f, 74.7f)
                lineToRelative(2.3f, -29.3f)
                curveToRelative(1f, -12.8f, -12.8f, -21.5f, -24f, -15.1f)
                lineTo(101.3f, 133.4f)
                curveTo(38.6f, 169.7f, 0f, 236.6f, 0f, 309f)
                curveTo(0f, 421.1f, 90.9f, 512f, 203f, 512f)
                curveTo(275.4f, 512f, 342.3f, 473.4f, 378.6f, 410.7f)
                lineTo(480.8f, 234.3f)
                curveToRelative(6.5f, -11.1f, -2.2f, -25f, -15.1f, -24f)
                lineToRelative(-29.3f, 2.3f)
                lineToRelative(74.7f, -194.2f)
                curveToRelative(0.6f, -1.5f, 0.9f, -3.2f, 0.9f, -4.8f)
                curveToRelative(0f, -7.5f, -6f, -13.5f, -13.5f, -13.5f)
                curveToRelative(-1.7f, 0f, -3.3f, 0.3f, -4.8f, 0.9f)
                close()
                moveTo(192f, 192f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, 256f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, -256f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(16f, 96f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, 32f)
                close()
            }
        }.build()
        return _Meteor!!
    }

@Suppress("ObjectPropertyName")
private var _Meteor: ImageVector? = null
