package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DisplaySettings: ImageVector
    get() {
        if (_DisplaySettings != null) {
            return _DisplaySettings!!
        }
        _DisplaySettings = ImageVector.Builder(
            name = "DisplaySettings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 17f)
                horizontalLineToRelative(16f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(14f, -3.25f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(15f, 7f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.25f)
                horizontalLineTo(18f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(11f)
                horizontalLineTo(15f)
                verticalLineTo(7f)
                close()
                moveTo(6f, 8.25f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(11f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-1.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8.25f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10.5f, 1.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(7f)
                horizontalLineTo(15f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(-6.5f, 2.5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(7.5f, 15f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(1.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _DisplaySettings!!
    }

@Suppress("ObjectPropertyName")
private var _DisplaySettings: ImageVector? = null
