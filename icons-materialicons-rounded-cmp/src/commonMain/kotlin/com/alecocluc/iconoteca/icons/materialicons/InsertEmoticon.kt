package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.InsertEmoticon: ImageVector
    get() {
        if (_InsertEmoticon != null) {
            return _InsertEmoticon!!
        }
        _InsertEmoticon = ImageVector.Builder(
            name = "InsertEmoticon",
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
                moveTo(8.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(9.33f, 11f, 8.5f, 11f)
                reflectiveCurveTo(7f, 10.33f, 7f, 9.5f)
                reflectiveCurveTo(7.67f, 8f, 8.5f, 8f)
                close()
                moveToRelative(8.25f, 6.75f)
                curveToRelative(-0.95f, 1.64f, -2.72f, 2.75f, -4.75f, 2.75f)
                reflectiveCurveToRelative(-3.8f, -1.11f, -4.75f, -2.75f)
                curveToRelative(-0.19f, -0.33f, 0.06f, -0.75f, 0.44f, -0.75f)
                horizontalLineToRelative(8.62f)
                curveToRelative(0.39f, 0f, 0.63f, 0.42f, 0.44f, 0.75f)
                close()
                moveTo(15.5f, 11f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(14.67f, 8f, 15.5f, 8f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _InsertEmoticon!!
    }

@Suppress("ObjectPropertyName")
private var _InsertEmoticon: ImageVector? = null
