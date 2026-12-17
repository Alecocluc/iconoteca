package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SortNumericUpAlt: ImageVector
    get() {
        if (_SortNumericUpAlt != null) {
            return _SortNumericUpAlt!!
        }
        _SortNumericUpAlt = ImageVector.Builder(
            name = "SortNumericUpAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150.6f, 41.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(96f, 141.3f)
                lineTo(96f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -306.7f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-96f, -96f)
                close()
                moveTo(365.1f, 206.6f)
                curveToRelative(-9.6f, 14.8f, -5.4f, 34.6f, 9.4f, 44.3f)
                reflectiveCurveToRelative(34.6f, 5.4f, 44.3f, -9.4f)
                lineToRelative(42.1f, -64.9f)
                curveToRelative(12.4f, -19.2f, 19.1f, -41.6f, 19.1f, -64.5f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                curveToRelative(0f, 36.1f, 23.9f, 66.7f, 56.8f, 76.6f)
                lineToRelative(-11.7f, 18f)
                close()
                moveTo(376f, 112f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(42.7f, 182f)
                curveToRelative(-8.3f, -6f, -19.1f, -7.7f, -28.8f, -4.4f)
                lineToRelative(-48f, 16f)
                curveToRelative(-16.8f, 5.6f, -25.8f, 23.7f, -20.2f, 40.5f)
                reflectiveCurveToRelative(23.7f, 25.8f, 40.5f, 20.2f)
                lineToRelative(5.9f, -2f)
                lineToRelative(0f, 51.6f)
                lineToRelative(-16f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -10.3f, -4.9f, -19.9f, -13.3f, -26f)
                close()
            }
        }.build()
        return _SortNumericUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SortNumericUpAlt: ImageVector? = null
