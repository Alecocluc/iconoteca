package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.StayPrimaryPortrait: ImageVector
    get() {
        if (_StayPrimaryPortrait != null) {
            return _StayPrimaryPortrait!!
        }
        _StayPrimaryPortrait = ImageVector.Builder(
            name = "StayPrimaryPortrait",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.01f, 1f)
                verticalLineToRelative(22f)
                horizontalLineTo(19f)
                verticalLineTo(1f)
                horizontalLineTo(5.01f)
                close()
                moveTo(17f, 19f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _StayPrimaryPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _StayPrimaryPortrait: ImageVector? = null
