package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Razorpay: ImageVector
    get() {
        if (_Razorpay != null) {
            return _Razorpay!!
        }
        _Razorpay = ImageVector.Builder(
            name = "Razorpay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.436f, 0f)
                lineToRelative(-11.91f, 7.773f)
                lineToRelative(-1.174f, 4.276f)
                lineToRelative(6.625f, -4.297f)
                lineTo(11.65f, 24f)
                horizontalLineToRelative(4.391f)
                lineToRelative(6.395f, -24f)
                close()
                moveTo(14.26f, 10.098f)
                lineTo(3.389f, 17.166f)
                lineTo(1.564f, 24f)
                horizontalLineToRelative(9.008f)
                lineToRelative(3.688f, -13.902f)
                close()
            }
        }.build()
        return _Razorpay!!
    }

@Suppress("ObjectPropertyName")
private var _Razorpay: ImageVector? = null
