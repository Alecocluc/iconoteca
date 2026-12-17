package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SmartDisplay: ImageVector
    get() {
        if (_SmartDisplay != null) {
            return _SmartDisplay!!
        }
        _SmartDisplay = ImageVector.Builder(
            name = "SmartDisplay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 18.01f)
                horizontalLineToRelative(16f)
                verticalLineTo(5.99f)
                horizontalLineTo(4f)
                verticalLineToRelative(12.02f)
                close()
                moveTo(9.5f, 7.5f)
                lineToRelative(7f, 4.5f)
                lineToRelative(-7f, 4.5f)
                verticalLineToRelative(-9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 7.5f)
                verticalLineToRelative(9f)
                lineToRelative(7f, -4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14.01f)
                horizontalLineTo(4f)
                verticalLineTo(5.99f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12.02f)
                close()
            }
        }.build()
        return _SmartDisplay!!
    }

@Suppress("ObjectPropertyName")
private var _SmartDisplay: ImageVector? = null
