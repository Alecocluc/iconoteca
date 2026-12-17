package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PermPhoneMsg: ImageVector
    get() {
        if (_PermPhoneMsg != null) {
            return _PermPhoneMsg!!
        }
        _PermPhoneMsg = ImageVector.Builder(
            name = "PermPhoneMsg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                verticalLineToRelative(10f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(1.21f, 14.37f)
                arcToRelative(15.045f, 15.045f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(2.53f, -2.53f)
                lineTo(8.54f, 3f)
                horizontalLineTo(3.03f)
                curveTo(2.45f, 13.18f, 10.82f, 21.55f, 21f, 20.97f)
                verticalLineToRelative(-5.51f)
                lineToRelative(-5.27f, -0.61f)
                lineToRelative(-2.52f, 2.52f)
                close()
            }
        }.build()
        return _PermPhoneMsg!!
    }

@Suppress("ObjectPropertyName")
private var _PermPhoneMsg: ImageVector? = null
