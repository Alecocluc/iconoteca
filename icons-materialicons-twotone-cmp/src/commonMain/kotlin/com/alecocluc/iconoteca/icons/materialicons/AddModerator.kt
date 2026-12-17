package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddModerator: ImageVector
    get() {
        if (_AddModerator != null) {
            return _AddModerator!!
        }
        _AddModerator = ImageVector.Builder(
            name = "AddModerator",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4.14f)
                lineTo(6f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 3.33f, 1.76f, 6.44f, 4.33f, 8.04f)
                curveToRelative(-1.56f, -4.89f, 2.5f, -9.8f, 7.67f, -9.05f)
                verticalLineTo(6.39f)
                lineToRelative(-6f, -2.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.33f, 19.13f)
                curveTo(7.76f, 17.53f, 6f, 14.42f, 6f, 11.09f)
                verticalLineToRelative(-4.7f)
                lineToRelative(6f, -2.25f)
                lineToRelative(6f, 2.25f)
                verticalLineToRelative(3.69f)
                curveToRelative(0.71f, 0.1f, 1.38f, 0.31f, 2f, 0.6f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                lineToRelative(-8f, 3f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(0.03f, -0.01f, 0.05f, -0.02f, 0.08f, -0.02f)
                curveToRelative(-0.79f, -0.79f, -1.4f, -1.76f, -1.75f, -2.85f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(3f, 5.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _AddModerator!!
    }

@Suppress("ObjectPropertyName")
private var _AddModerator: ImageVector? = null
