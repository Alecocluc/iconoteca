package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NotInterested: ImageVector
    get() {
        if (_NotInterested != null) {
            return _NotInterested!!
        }
        _NotInterested = ImageVector.Builder(
            name = "NotInterested",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                curveToRelative(0f, -1.85f, 0.63f, -3.55f, 1.69f, -4.9f)
                lineTo(16.9f, 18.31f)
                arcTo(7.902f, 7.902f, 0f, false, true, 12f, 20f)
                close()
                moveToRelative(6.31f, -3.1f)
                lineTo(7.1f, 5.69f)
                arcTo(7.902f, 7.902f, 0f, false, true, 12f, 4f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                curveToRelative(0f, 1.85f, -0.63f, 3.55f, -1.69f, 4.9f)
                close()
            }
        }.build()
        return _NotInterested!!
    }

@Suppress("ObjectPropertyName")
private var _NotInterested: ImageVector? = null
