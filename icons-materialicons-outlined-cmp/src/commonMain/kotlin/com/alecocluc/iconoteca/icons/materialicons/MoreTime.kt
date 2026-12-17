package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MoreTime: ImageVector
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
                moveTo(10f, 8f)
                verticalLineToRelative(6f)
                lineToRelative(4.7f, 2.9f)
                lineToRelative(0.8f, -1.2f)
                lineToRelative(-4f, -2.4f)
                verticalLineTo(8f)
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
                moveTo(20f, 5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _MoreTime!!
    }

@Suppress("ObjectPropertyName")
private var _MoreTime: ImageVector? = null
