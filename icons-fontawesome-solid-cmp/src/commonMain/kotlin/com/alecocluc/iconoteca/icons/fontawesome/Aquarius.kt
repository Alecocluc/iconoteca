package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Aquarius: ImageVector
    get() {
        if (_Aquarius != null) {
            return _Aquarius!!
        }
        _Aquarius = ImageVector.Builder(
            name = "Aquarius",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(401.7f, 291.4f)
                curveToRelative(9f, -4.5f, 19.6f, -4.5f, 28.6f, 0f)
                lineToRelative(128f, 64f)
                curveToRelative(15.8f, 7.9f, 22.2f, 27.1f, 14.3f, 42.9f)
                reflectiveCurveToRelative(-27.1f, 22.2f, -42.9f, 14.3f)
                lineTo(416f, 355.8f)
                lineTo(302.3f, 412.6f)
                curveToRelative(-9f, 4.5f, -19.6f, 4.5f, -28.6f, 0f)
                lineTo(160f, 355.8f)
                lineTo(46.3f, 412.6f)
                curveToRelative(-15.8f, 7.9f, -35f, 1.5f, -42.9f, -14.3f)
                reflectiveCurveToRelative(-1.5f, -35f, 14.3f, -42.9f)
                lineToRelative(128f, -64f)
                curveToRelative(9f, -4.5f, 19.6f, -4.5f, 28.6f, 0f)
                lineTo(288f, 348.2f)
                lineTo(401.7f, 291.4f)
                close()
                moveToRelative(3.4f, -193.5f)
                curveToRelative(8.2f, -3f, 17.3f, -2.5f, 25.2f, 1.5f)
                lineToRelative(128f, 64f)
                curveToRelative(15.8f, 7.9f, 22.2f, 27.1f, 14.3f, 42.9f)
                reflectiveCurveToRelative(-27.1f, 22.2f, -42.9f, 14.3f)
                lineTo(416f, 163.8f)
                lineTo(302.3f, 220.6f)
                curveToRelative(-9f, 4.5f, -19.6f, 4.5f, -28.6f, 0f)
                lineTo(160f, 163.8f)
                lineTo(46.3f, 220.6f)
                curveToRelative(-15.8f, 7.9f, -35f, 1.5f, -42.9f, -14.3f)
                reflectiveCurveToRelative(-1.5f, -35f, 14.3f, -42.9f)
                lineToRelative(128f, -64f)
                lineToRelative(3.4f, -1.5f)
                curveToRelative(8.2f, -3f, 17.3f, -2.5f, 25.2f, 1.5f)
                lineToRelative(113.7f, 56.8f)
                lineToRelative(113.7f, -56.8f)
                lineToRelative(3.4f, -1.5f)
                close()
            }
        }.build()
        return _Aquarius!!
    }

@Suppress("ObjectPropertyName")
private var _Aquarius: ImageVector? = null
