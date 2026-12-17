package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mainwp: ImageVector
    get() {
        if (_Mainwp != null) {
            return _Mainwp!!
        }
        _Mainwp = ImageVector.Builder(
            name = "Mainwp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveToRelative(0f, 2.4004f)
                curveToRelative(1.3251f, 0f, 2.4004f, 1.0752f, 2.4004f, 2.4004f)
                arcToRelative(2.397f, 2.397f, 0f, false, true, -0.7031f, 1.6953f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -0.5957f, 0.4355f)
                lineTo(16.08f, 19.1992f)
                lineTo(12f, 21.6016f)
                lineToRelative(-4.08f, -2.4024f)
                lineToRelative(2.9784f, -12.2676f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -0.5937f, -0.4355f)
                arcToRelative(2.397f, 2.397f, 0f, false, true, -0.7031f, -1.6953f)
                curveToRelative(0f, -1.3252f, 1.0732f, -2.4004f, 2.3984f, -2.4004f)
            }
        }.build()
        return _Mainwp!!
    }

@Suppress("ObjectPropertyName")
private var _Mainwp: ImageVector? = null
