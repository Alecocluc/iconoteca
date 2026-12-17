package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RollerShades: ImageVector
    get() {
        if (_RollerShades != null) {
            return _RollerShades!!
        }
        _RollerShades = ImageVector.Builder(
            name = "RollerShades",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-2f, 0f)
                horizontalLineTo(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.82f)
                arcTo(1.746f, 1.746f, 0f, false, false, 12f, 18f)
                arcToRelative(1.746f, 1.746f, 0f, false, false, 1f, -3.18f)
                verticalLineTo(13f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _RollerShades!!
    }

@Suppress("ObjectPropertyName")
private var _RollerShades: ImageVector? = null
