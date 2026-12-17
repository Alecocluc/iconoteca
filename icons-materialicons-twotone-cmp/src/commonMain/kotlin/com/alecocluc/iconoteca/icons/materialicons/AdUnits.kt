package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AdUnits: ImageVector
    get() {
        if (_AdUnits != null) {
            return _AdUnits!!
        }
        _AdUnits = ImageVector.Builder(
            name = "AdUnits",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 1f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7f, 4f)
                verticalLineTo(3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 14f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _AdUnits!!
    }

@Suppress("ObjectPropertyName")
private var _AdUnits: ImageVector? = null
