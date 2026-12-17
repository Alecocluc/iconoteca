package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WatchLater: ImageVector
    get() {
        if (_WatchLater != null) {
            return _WatchLater!!
        }
        _WatchLater = ImageVector.Builder(
            name = "WatchLater",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveToRelative(3.55f, 13.8f)
                lineToRelative(-4.08f, -2.51f)
                curveToRelative(-0.3f, -0.18f, -0.48f, -0.5f, -0.48f, -0.85f)
                verticalLineTo(7.75f)
                curveToRelative(0.01f, -0.41f, 0.35f, -0.75f, 0.76f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.45f)
                lineToRelative(3.84f, 2.31f)
                curveToRelative(0.36f, 0.22f, 0.48f, 0.69f, 0.26f, 1.05f)
                curveToRelative(-0.22f, 0.35f, -0.69f, 0.46f, -1.05f, 0.24f)
                close()
            }
        }.build()
        return _WatchLater!!
    }

@Suppress("ObjectPropertyName")
private var _WatchLater: ImageVector? = null
