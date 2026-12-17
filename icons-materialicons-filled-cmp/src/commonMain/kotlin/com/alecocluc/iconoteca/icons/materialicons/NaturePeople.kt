package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NaturePeople: ImageVector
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
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                reflectiveCurveToRelative(-7f, 3.13f, -7f, 7f)
                arcTo(6.98f, 6.98f, 0f, false, false, 14f, 16.06f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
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
