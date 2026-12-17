package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bigcartel: ImageVector
    get() {
        if (_Bigcartel != null) {
            return _Bigcartel!!
        }
        _Bigcartel = ImageVector.Builder(
            name = "Bigcartel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13.068f)
                verticalLineToRelative(-1.006f)
                curveToRelative(0f, -0.63f, 0.252f, -1.256f, 0.88f, -1.508f)
                lineToRelative(7.79f, -4.9f)
                curveToRelative(0.503f, -0.252f, 0.755f, -0.88f, 0.755f, -1.51f)
                verticalLineTo(0f)
                lineTo(12f, 6.03f)
                lineTo(2.575f, 0f)
                verticalLineToRelative(12.69f)
                curveToRelative(0f, 3.394f, 1.51f, 6.284f, 4.02f, 7.917f)
                lineTo(11.875f, 24f)
                lineToRelative(5.28f, -3.393f)
                curveToRelative(2.513f, -1.51f, 4.02f, -4.398f, 4.02f, -7.916f)
                verticalLineTo(7.036f)
                lineTo(12f, 13.068f)
                close()
            }
        }.build()
        return _Bigcartel!!
    }

@Suppress("ObjectPropertyName")
private var _Bigcartel: ImageVector? = null
