package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ReportOff: ImageVector
    get() {
        if (_ReportOff != null) {
            return _ReportOff!!
        }
        _ReportOff = ImageVector.Builder(
            name = "ReportOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.92f)
                lineToRelative(6.91f, 6.91f)
                lineToRelative(1.09f, -1.1f)
                verticalLineTo(8.27f)
                lineTo(15.73f, 3f)
                horizontalLineTo(8.27f)
                lineTo(7.18f, 4.1f)
                lineTo(11f, 7.92f)
                close()
                moveToRelative(11.27f, 14.73f)
                lineToRelative(-20f, -20.01f)
                lineTo(1f, 2.99f)
                lineToRelative(3.64f, 3.64f)
                lineTo(3f, 8.27f)
                verticalLineToRelative(7.46f)
                lineTo(8.27f, 21f)
                horizontalLineToRelative(7.46f)
                lineToRelative(1.64f, -1.63f)
                lineTo(21f, 23f)
                lineToRelative(1.27f, -1.27f)
                close()
                moveTo(12f, 17.3f)
                curveToRelative(-0.72f, 0f, -1.3f, -0.58f, -1.3f, -1.3f)
                reflectiveCurveToRelative(0.58f, -1.3f, 1.3f, -1.3f)
                reflectiveCurveToRelative(1.3f, 0.58f, 1.3f, 1.3f)
                reflectiveCurveToRelative(-0.58f, 1.3f, -1.3f, 1.3f)
                close()
            }
        }.build()
        return _ReportOff!!
    }

@Suppress("ObjectPropertyName")
private var _ReportOff: ImageVector? = null
