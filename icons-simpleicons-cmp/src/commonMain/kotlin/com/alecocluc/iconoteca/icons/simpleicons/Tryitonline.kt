package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tryitonline: ImageVector
    get() {
        if (_Tryitonline != null) {
            return _Tryitonline!!
        }
        _Tryitonline = ImageVector.Builder(
            name = "Tryitonline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(17.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                close()
                moveToRelative(10.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(8.25f, 0f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, -4.5f, 4.5f)
                curveToRelative(0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f)
                reflectiveCurveToRelative(4.5f, -2.02f, 4.5f, -4.5f)
                reflectiveCurveTo(21.98f, 9f, 19.5f, 9f)
                close()
                moveToRelative(0f, 1.5f)
                curveToRelative(1.67f, 0f, 3f, 1.33f, 3f, 3f)
                reflectiveCurveToRelative(-1.33f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.33f, -3f, -3f)
                reflectiveCurveToRelative(1.33f, -3f, 3f, -3f)
                close()
            }
        }.build()
        return _Tryitonline!!
    }

@Suppress("ObjectPropertyName")
private var _Tryitonline: ImageVector? = null
