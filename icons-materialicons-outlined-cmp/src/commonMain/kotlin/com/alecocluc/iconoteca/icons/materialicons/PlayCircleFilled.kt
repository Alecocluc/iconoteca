package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlayCircleFilled: ImageVector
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
                moveToRelative(-2f, 14.5f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, 4.5f)
                lineToRelative(-6f, 4.5f)
                close()
            }
        }.build()
        return _PlayCircleFilled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircleFilled: ImageVector? = null
