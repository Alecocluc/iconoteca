package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AccessAlarm: ImageVector
    get() {
        if (_AccessAlarm != null) {
            return _AccessAlarm!!
        }
        _AccessAlarm = ImageVector.Builder(
            name = "AccessAlarm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 6f)
                curveToRelative(-3.87f, 0f, -7f, 3.13f, -7f, 7f)
                reflectiveCurveToRelative(3.13f, 7f, 7f, 7f)
                reflectiveCurveToRelative(7f, -3.13f, 7f, -7f)
                reflectiveCurveToRelative(-3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(3.75f, 10.85f)
                lineTo(11f, 14f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(5.25f)
                lineToRelative(4f, 2.37f)
                lineToRelative(-0.75f, 1.23f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.97f, 0f, -9f, 4.03f, -9f, 9f)
                reflectiveCurveToRelative(4.02f, 9f, 9f, 9f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -18f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-3.87f, 0f, -7f, -3.13f, -7f, -7f)
                reflectiveCurveToRelative(3.13f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.13f, 7f, 7f)
                reflectiveCurveToRelative(-3.13f, 7f, -7f, 7f)
                close()
                moveToRelative(0.5f, -12f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                lineToRelative(4.75f, 2.85f)
                lineToRelative(0.75f, -1.23f)
                lineToRelative(-4f, -2.37f)
                close()
                moveTo(22f, 5.72f)
                lineToRelative(-4.6f, -3.86f)
                lineToRelative(-1.29f, 1.53f)
                lineToRelative(4.6f, 3.86f)
                close()
                moveTo(7.88f, 3.39f)
                lineTo(6.6f, 1.86f)
                lineTo(2f, 5.71f)
                lineToRelative(1.29f, 1.53f)
                close()
            }
        }.build()
        return _AccessAlarm!!
    }

@Suppress("ObjectPropertyName")
private var _AccessAlarm: ImageVector? = null
