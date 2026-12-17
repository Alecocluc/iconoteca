package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Nightlife: ImageVector
    get() {
        if (_Nightlife != null) {
            return _Nightlife!!
        }
        _Nightlife = ImageVector.Builder(
            name = "Nightlife",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5f)
                horizontalLineToRelative(14f)
                lineToRelative(-6f, 9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                lineTo(1f, 5f)
                close()
                moveToRelative(9.1f, 4f)
                lineToRelative(1.4f, -2f)
                horizontalLineTo(4.49f)
                lineToRelative(1.4f, 2f)
                horizontalLineToRelative(4.21f)
                close()
                moveTo(17f, 5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Nightlife!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlife: ImageVector? = null
