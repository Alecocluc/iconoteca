package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.UTurnRight: ImageVector
    get() {
        if (_UTurnRight != null) {
            return _UTurnRight!!
        }
        _UTurnRight = ImageVector.Builder(
            name = "UTurnRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                verticalLineToRelative(4.17f)
                lineToRelative(-1.59f, -1.59f)
                lineTo(13f, 13f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(18f, 13.17f)
                verticalLineTo(9f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                reflectiveCurveTo(6f, 5.69f, 6f, 9f)
                close()
            }
        }.build()
        return _UTurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _UTurnRight: ImageVector? = null
