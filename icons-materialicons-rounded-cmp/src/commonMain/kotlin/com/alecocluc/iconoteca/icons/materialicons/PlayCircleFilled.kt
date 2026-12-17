package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PlayCircleFilled: ImageVector
    get() {
        if (_PlayCircleFilled != null) {
            return _PlayCircleFilled!!
        }
        _PlayCircleFilled = ImageVector.Builder(
            name = "PlayCircleFilled",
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
                moveToRelative(-2f, 13.5f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, -0.4f)
                lineToRelative(4.67f, 3.5f)
                curveToRelative(0.27f, 0.2f, 0.27f, 0.6f, 0f, 0.8f)
                lineToRelative(-4.67f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                close()
            }
        }.build()
        return _PlayCircleFilled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircleFilled: ImageVector? = null
