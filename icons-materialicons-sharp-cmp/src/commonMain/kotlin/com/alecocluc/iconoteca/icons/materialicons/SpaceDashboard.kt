package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SpaceDashboard: ImageVector
    get() {
        if (_SpaceDashboard != null) {
            return _SpaceDashboard!!
        }
        _SpaceDashboard = ImageVector.Builder(
            name = "SpaceDashboard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 21f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(18f)
                close()
                moveToRelative(2f, 0f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(8f, -11f)
                verticalLineTo(3f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _SpaceDashboard!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceDashboard: ImageVector? = null
