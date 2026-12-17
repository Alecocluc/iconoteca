package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonHalfDress: ImageVector
    get() {
        if (_PersonHalfDress != null) {
            return _PersonHalfDress!!
        }
        _PersonHalfDress = ImageVector.Builder(
            name = "PersonHalfDress",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(143.4f, -3.9f)
                curveToRelative(9.7f, -16.8f, 27.8f, -28.1f, 48.6f, -28.1f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                curveToRelative(0f, 25.4f, -16.9f, 46.8f, -40f, 53.7f)
                lineToRelative(0f, 0f)
                curveToRelative(-5.1f, 1.5f, -10.4f, 2.3f, -16f, 2.3f)
                curveToRelative(-30.9f, 0f, -56f, -25.1f, -56f, -56f)
                lineToRelative(0f, 0f)
                curveToRelative(0f, -10.1f, 2.7f, -19.7f, 7.4f, -27.9f)
                close()
                moveTo(318.3f, 299.1f)
                lineTo(272f, 236.7f)
                lineTo(272f, 512f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -160f)
                lineToRelative(0f, -0.4f)
                lineToRelative(0f, -238.6f)
                curveToRelative(36.2f, 4.4f, 69.2f, 23.4f, 91.2f, 53f)
                lineToRelative(70.5f, 95f)
                curveToRelative(10.5f, 14.2f, 7.6f, 34.2f, -6.6f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.6f, -44.8f, -6.6f)
                close()
                moveTo(176f, 113f)
                lineToRelative(0f, 399f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(-25.8f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, -10.7f, -15.2f, -21.1f)
                lineToRelative(43f, -129f)
                lineToRelative(-48.3f, 65.1f)
                curveToRelative(-10.5f, 14.2f, -30.6f, 17.2f, -44.8f, 6.6f)
                reflectiveCurveToRelative(-17.2f, -30.6f, -6.6f, -44.8f)
                lineToRelative(70.5f, -95f)
                curveToRelative(22f, -29.6f, 55.1f, -48.6f, 91.2f, -53f)
                close()
            }
        }.build()
        return _PersonHalfDress!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHalfDress: ImageVector? = null
