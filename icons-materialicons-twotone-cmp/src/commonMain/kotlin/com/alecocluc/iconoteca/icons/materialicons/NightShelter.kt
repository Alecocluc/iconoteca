package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NightShelter: ImageVector
    get() {
        if (_NightShelter != null) {
            return _NightShelter!!
        }
        _NightShelter = ImageVector.Builder(
            name = "NightShelter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 5.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                moveToRelative(3f, 6.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(8f)
                verticalLineTo(11f)
                horizontalLineTo(7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-5.25f, 0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 5.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                moveTo(12f, 3f)
                lineTo(4f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                close()
                moveToRelative(3f, 9f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(8f)
                verticalLineTo(11f)
                horizontalLineTo(7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-5.25f, 0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _NightShelter!!
    }

@Suppress("ObjectPropertyName")
private var _NightShelter: ImageVector? = null
