package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Database: ImageVector
    get() {
        if (_Database != null) {
            return _Database!!
        }
        _Database = ImageVector.Builder(
            name = "Database",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 205.8f)
                curveToRelative(-14.8f, 9.8f, -31.8f, 17.7f, -49.5f, 24f)
                curveToRelative(-47f, 16.8f, -108.7f, 26.2f, -174.5f, 26.2f)
                reflectiveCurveTo(96.4f, 246.5f, 49.5f, 229.8f)
                curveToRelative(-17.6f, -6.3f, -34.7f, -14.2f, -49.5f, -24f)
                lineTo(0f, 288f)
                curveToRelative(0f, 44.2f, 100.3f, 80f, 224f, 80f)
                reflectiveCurveToRelative(224f, -35.8f, 224f, -80f)
                lineToRelative(0f, -82.2f)
                close()
                moveToRelative(0f, -77.8f)
                lineToRelative(0f, -48f)
                curveTo(448f, 35.8f, 347.7f, 0f, 224f, 0f)
                reflectiveCurveTo(0f, 35.8f, 0f, 80f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 44.2f, 100.3f, 80f, 224f, 80f)
                reflectiveCurveToRelative(224f, -35.8f, 224f, -80f)
                close()
                moveTo(398.5f, 389.8f)
                curveTo(351.6f, 406.5f, 289.9f, 416f, 224f, 416f)
                reflectiveCurveTo(96.4f, 406.5f, 49.5f, 389.8f)
                curveToRelative(-17.6f, -6.3f, -34.7f, -14.2f, -49.5f, -24f)
                lineTo(0f, 432f)
                curveToRelative(0f, 44.2f, 100.3f, 80f, 224f, 80f)
                reflectiveCurveToRelative(224f, -35.8f, 224f, -80f)
                lineToRelative(0f, -66.2f)
                curveToRelative(-14.8f, 9.8f, -31.8f, 17.7f, -49.5f, 24f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null
