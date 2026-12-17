package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CancelScheduleSend: ImageVector
    get() {
        if (_CancelScheduleSend != null) {
            return _CancelScheduleSend!!
        }
        _CancelScheduleSend = ImageVector.Builder(
            name = "CancelScheduleSend",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 9f)
                curveToRelative(-0.42f, 0f, -0.83f, 0.04f, -1.24f, 0.11f)
                lineTo(1.01f, 3f)
                lineTo(1f, 10f)
                lineToRelative(9f, 2f)
                lineToRelative(-9f, 2f)
                lineToRelative(0.01f, 7f)
                lineToRelative(8.07f, -3.46f)
                curveTo(9.59f, 21.19f, 12.71f, 24f, 16.5f, 24f)
                curveToRelative(4.14f, 0f, 7.5f, -3.36f, 7.5f, -7.5f)
                reflectiveCurveTo(20.64f, 9f, 16.5f, 9f)
                close()
                moveToRelative(0f, 13f)
                curveToRelative(-3.03f, 0f, -5.5f, -2.47f, -5.5f, -5.5f)
                reflectiveCurveToRelative(2.47f, -5.5f, 5.5f, -5.5f)
                reflectiveCurveToRelative(5.5f, 2.47f, 5.5f, 5.5f)
                reflectiveCurveToRelative(-2.47f, 5.5f, -5.5f, 5.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.27f, 14.03f)
                lineToRelative(-1.77f, 1.76f)
                lineToRelative(-1.77f, -1.76f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(1.76f, 1.77f)
                lineToRelative(-1.76f, 1.77f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(1.77f, -1.76f)
                lineToRelative(1.77f, 1.76f)
                lineToRelative(0.7f, -0.7f)
                lineToRelative(-1.76f, -1.77f)
                lineToRelative(1.76f, -1.77f)
                close()
            }
        }.build()
        return _CancelScheduleSend!!
    }

@Suppress("ObjectPropertyName")
private var _CancelScheduleSend: ImageVector? = null
