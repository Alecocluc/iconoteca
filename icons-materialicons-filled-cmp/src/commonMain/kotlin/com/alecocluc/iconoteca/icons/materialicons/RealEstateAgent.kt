package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.RealEstateAgent: ImageVector
    get() {
        if (_RealEstateAgent != null) {
            return _RealEstateAgent!!
        }
        _RealEstateAgent = ImageVector.Builder(
            name = "RealEstateAgent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 22f)
                horizontalLineToRelative(4f)
                verticalLineTo(11f)
                horizontalLineTo(1f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(19f, -5f)
                horizontalLineToRelative(-7f)
                lineToRelative(-2.09f, -0.73f)
                lineToRelative(0.33f, -0.94f)
                lineTo(13f, 16f)
                horizontalLineToRelative(2.82f)
                curveToRelative(0.65f, 0f, 1.18f, -0.53f, 1.18f, -1.18f)
                curveToRelative(0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f)
                lineTo(8.97f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(9.02f)
                lineTo(14f, 22f)
                lineToRelative(8f, -3f)
                curveToRelative(-0.01f, -1.1f, -0.89f, -2f, -2f, -2f)
                close()
                moveTo(14f, 1.5f)
                lineToRelative(-7f, 5f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                lineToRelative(8.14f, 3.26f)
                curveTo(18.26f, 12.71f, 19f, 13.79f, 19f, 15f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.5f)
                lineToRelative(-7f, -5f)
                close()
                moveToRelative(-0.5f, 8.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _RealEstateAgent!!
    }

@Suppress("ObjectPropertyName")
private var _RealEstateAgent: ImageVector? = null
