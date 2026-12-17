package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.RiceBowl: ImageVector
    get() {
        if (_RiceBowl != null) {
            return _RiceBowl!!
        }
        _RiceBowl = ImageVector.Builder(
            name = "RiceBowl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                reflectiveCurveTo(2f, 6.48f, 2f, 12f)
                curveToRelative(0f, 3.69f, 2.47f, 6.86f, 6f, 8.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1.75f)
                curveToRelative(3.53f, -1.39f, 6f, -4.56f, 6f, -8.25f)
                close()
                moveToRelative(-2f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(5.08f)
                curveToRelative(2.39f, 1.39f, 4f, 3.97f, 4f, 6.92f)
                close()
                moveToRelative(-6f, -7.74f)
                verticalLineTo(12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4.26f)
                curveToRelative(0.64f, -0.16f, 1.31f, -0.26f, 2f, -0.26f)
                reflectiveCurveToRelative(1.36f, 0.1f, 2f, 0.26f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -2.95f, 1.61f, -5.53f, 4f, -6.92f)
                verticalLineTo(12f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _RiceBowl!!
    }

@Suppress("ObjectPropertyName")
private var _RiceBowl: ImageVector? = null
