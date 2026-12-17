package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RealEstateAgent: ImageVector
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
                moveTo(14f, 1.5f)
                lineToRelative(-7f, 5f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                lineToRelative(10f, 4f)
                verticalLineToRelative(2f)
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
                moveTo(22f, 19f)
                lineToRelative(-8f, 3f)
                lineToRelative(-7f, -1.98f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.97f)
                lineTo(17f, 14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                lineToRelative(-1.76f, -0.68f)
                lineToRelative(-0.33f, 0.94f)
                lineTo(13f, 17f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _RealEstateAgent!!
    }

@Suppress("ObjectPropertyName")
private var _RealEstateAgent: ImageVector? = null
