package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.StayCurrentLandscape: ImageVector
    get() {
        if (_StayCurrentLandscape != null) {
            return _StayCurrentLandscape!!
        }
        _StayCurrentLandscape = ImageVector.Builder(
            name = "StayCurrentLandscape",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 19f)
                horizontalLineToRelative(22f)
                verticalLineTo(5f)
                horizontalLineTo(1f)
                verticalLineToRelative(14f)
                close()
                moveTo(19f, 7f)
                verticalLineToRelative(10f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _StayCurrentLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _StayCurrentLandscape: ImageVector? = null
