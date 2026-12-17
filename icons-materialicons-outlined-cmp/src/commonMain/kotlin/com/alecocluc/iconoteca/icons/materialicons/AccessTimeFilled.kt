package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AccessTimeFilled: ImageVector
    get() {
        if (_AccessTimeFilled != null) {
            return _AccessTimeFilled!!
        }
        _AccessTimeFilled = ImageVector.Builder(
            name = "AccessTimeFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 2f)
                curveTo(6.47f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 9.99f, 10f)
                curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
                reflectiveCurveTo(17.52f, 2f, 11.99f, 2f)
                close()
                moveToRelative(3.3f, 14.71f)
                lineTo(11f, 12.41f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4.59f)
                lineToRelative(3.71f, 3.71f)
                lineToRelative(-1.42f, 1.41f)
                close()
            }
        }.build()
        return _AccessTimeFilled!!
    }

@Suppress("ObjectPropertyName")
private var _AccessTimeFilled: ImageVector? = null
