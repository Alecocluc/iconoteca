package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ListCheck: ImageVector
    get() {
        if (_ListCheck != null) {
            return _ListCheck!!
        }
        _ListCheck = ImageVector.Builder(
            name = "ListCheck",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.8f, 36.3f)
                curveToRelative(10.9f, 7.6f, 13.5f, 22.6f, 5.9f, 33.4f)
                lineToRelative(-56f, 80f)
                curveToRelative(-4.1f, 5.8f, -10.5f, 9.5f, -17.6f, 10.1f)
                reflectiveCurveTo(52f, 158f, 47f, 153f)
                lineTo(7f, 113f)
                curveTo(-2.3f, 103.6f, -2.3f, 88.4f, 7f, 79f)
                reflectiveCurveTo(31.6f, 69.7f, 41f, 79f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(39.6f, -56.6f)
                curveToRelative(7.6f, -10.9f, 22.6f, -13.5f, 33.4f, -5.9f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(10.9f, 7.6f, 13.5f, 22.6f, 5.9f, 33.4f)
                lineToRelative(-56f, 80f)
                curveToRelative(-4.1f, 5.8f, -10.5f, 9.5f, -17.6f, 10.1f)
                reflectiveCurveTo(52f, 318f, 47f, 313f)
                lineTo(7f, 273f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(39.6f, -56.6f)
                curveToRelative(7.6f, -10.9f, 22.6f, -13.5f, 33.4f, -5.9f)
                close()
                moveTo(224f, 96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(160f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-288f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(64f, 376f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
            }
        }.build()
        return _ListCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ListCheck: ImageVector? = null
