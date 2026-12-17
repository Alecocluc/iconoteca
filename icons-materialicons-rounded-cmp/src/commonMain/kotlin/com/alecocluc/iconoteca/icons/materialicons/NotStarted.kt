package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NotStarted: ImageVector
    get() {
        if (_NotStarted != null) {
            return _NotStarted!!
        }
        _NotStarted = ImageVector.Builder(
            name = "NotStarted",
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
                moveToRelative(-1f, 13f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(5.02f, -2.22f)
                lineToRelative(-2.4f, 1.92f)
                arcToRelative(0.998f, 0.998f, 0f, false, true, -1.62f, -0.78f)
                verticalLineToRelative(-3.84f)
                curveToRelative(0f, -0.84f, 0.97f, -1.3f, 1.62f, -0.78f)
                lineToRelative(2.4f, 1.92f)
                curveToRelative(0.5f, 0.4f, 0.5f, 1.16f, 0f, 1.56f)
                close()
            }
        }.build()
        return _NotStarted!!
    }

@Suppress("ObjectPropertyName")
private var _NotStarted: ImageVector? = null
