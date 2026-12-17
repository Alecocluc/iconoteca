package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pubmed: ImageVector
    get() {
        if (_Pubmed != null) {
            return _Pubmed!!
        }
        _Pubmed = ImageVector.Builder(
            name = "Pubmed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.23f, 7.982f)
                lineToRelative(0.006f, -1.005f)
                curveTo(7.846f, 1.417f, 5.096f, 0f, 5.096f, 0f)
                lineToRelative(0.048f, 2.291f)
                curveTo(3.73f, 1.056f, 2.6f, 1.444f, 2.6f, 1.444f)
                lineToRelative(0.118f, 15.307f)
                reflectiveCurveToRelative(4.218f, -1.796f, 5.428f, 5.505f)
                curveTo(10.238f, 13.535f, 21.401f, 24f, 21.401f, 24f)
                verticalLineTo(9f)
                reflectiveCurveTo(10.52f, -0.18f, 8.231f, 7.982f)
                close()
                moveToRelative(9.79f, 9.941f)
                lineToRelative(-1.046f, -5.232f)
                lineToRelative(-1.904f, 4.507f)
                horizontalLineToRelative(-0.96f)
                lineToRelative(-1.72f, -4.301f)
                lineToRelative(-1.046f, 5.04f)
                horizontalLineTo(9.321f)
                lineToRelative(2.093f, -9.39f)
                horizontalLineToRelative(0.802f)
                lineToRelative(2.491f, 5.543f)
                lineToRelative(2.508f, -5.557f)
                horizontalLineToRelative(0.869f)
                lineToRelative(2.075f, 9.39f)
                horizontalLineToRelative(-2.138f)
                close()
            }
        }.build()
        return _Pubmed!!
    }

@Suppress("ObjectPropertyName")
private var _Pubmed: ImageVector? = null
