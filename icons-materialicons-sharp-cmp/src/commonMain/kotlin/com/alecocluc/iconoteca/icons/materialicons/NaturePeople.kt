package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NaturePeople: ImageVector
    get() {
        if (_NaturePeople != null) {
            return _NaturePeople!!
        }
        _NaturePeople = ImageVector.Builder(
            name = "NaturePeople",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.17f, 9.17f)
                curveToRelative(0f, -3.91f, -3.19f, -7.06f, -7.11f, -7f)
                curveToRelative(-3.83f, 0.06f, -6.99f, 3.37f, -6.88f, 7.19f)
                arcToRelative(6.986f, 6.986f, 0f, false, false, 5.83f, 6.7f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-5f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3.88f)
                arcToRelative(7f, 7f, 0f, false, false, 6.17f, -6.95f)
                close()
                moveTo(4.5f, 11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(5.33f, 8f, 4.5f, 8f)
                reflectiveCurveTo(3f, 8.67f, 3f, 9.5f)
                reflectiveCurveTo(3.67f, 11f, 4.5f, 11f)
                close()
            }
        }.build()
        return _NaturePeople!!
    }

@Suppress("ObjectPropertyName")
private var _NaturePeople: ImageVector? = null
