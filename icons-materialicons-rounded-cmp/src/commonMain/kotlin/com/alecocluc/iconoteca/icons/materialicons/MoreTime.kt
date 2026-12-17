package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MoreTime: ImageVector
    get() {
        if (_MoreTime != null) {
            return _MoreTime!!
        }
        _MoreTime = ImageVector.Builder(
            name = "MoreTime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 8f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                verticalLineToRelative(4.69f)
                curveToRelative(0f, 0.35f, 0.18f, 0.67f, 0.47f, 0.85f)
                lineToRelative(3.64f, 2.24f)
                arcToRelative(0.713f, 0.713f, 0f, true, false, 0.74f, -1.22f)
                lineTo(11.5f, 13.3f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.92f, 12f)
                arcTo(6.957f, 6.957f, 0f, false, true, 11f, 20f)
                curveToRelative(-3.9f, 0f, -7f, -3.1f, -7f, -7f)
                reflectiveCurveToRelative(3.1f, -7f, 7f, -7f)
                curveToRelative(0.7f, 0f, 1.37f, 0.1f, 2f, 0.29f)
                verticalLineTo(4.23f)
                curveToRelative(-0.64f, -0.15f, -1.31f, -0.23f, -2f, -0.23f)
                curveToRelative(-5f, 0f, -9f, 4f, -9f, 9f)
                reflectiveCurveToRelative(4f, 9f, 9f, 9f)
                arcToRelative(8.963f, 8.963f, 0f, false, false, 8.94f, -10f)
                horizontalLineToRelative(-2.02f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _MoreTime!!
    }

@Suppress("ObjectPropertyName")
private var _MoreTime: ImageVector? = null
