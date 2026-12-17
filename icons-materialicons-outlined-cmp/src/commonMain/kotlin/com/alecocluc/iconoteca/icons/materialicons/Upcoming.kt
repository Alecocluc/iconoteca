package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Upcoming: ImageVector
    get() {
        if (_Upcoming != null) {
            return _Upcoming!!
        }
        _Upcoming = ImageVector.Builder(
            name = "Upcoming",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.6f, 10.81f)
                lineTo(16.19f, 9.4f)
                lineToRelative(3.56f, -3.55f)
                lineToRelative(1.41f, 1.41f)
                curveToRelative(-0.11f, 0.03f, -3.56f, 3.55f, -3.56f, 3.55f)
                close()
                moveTo(13f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(-6.6f, 7.81f)
                lineTo(7.81f, 9.4f)
                lineTo(4.26f, 5.84f)
                lineTo(2.84f, 7.26f)
                curveToRelative(0.11f, 0.03f, 3.56f, 3.55f, 3.56f, 3.55f)
                close()
                moveTo(20f, 14f)
                horizontalLineToRelative(-3.42f)
                curveToRelative(-0.77f, 1.76f, -2.54f, 3f, -4.58f, 3f)
                reflectiveCurveToRelative(-3.81f, -1.24f, -4.58f, -3f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-5f)
                moveToRelative(0f, -2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _Upcoming!!
    }

@Suppress("ObjectPropertyName")
private var _Upcoming: ImageVector? = null
