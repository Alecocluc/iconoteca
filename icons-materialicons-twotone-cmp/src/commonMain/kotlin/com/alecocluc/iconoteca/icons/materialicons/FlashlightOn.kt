package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FlashlightOn: ImageVector
    get() {
        if (_FlashlightOn != null) {
            return _FlashlightOn!!
        }
        _FlashlightOn = ImageVector.Builder(
            name = "FlashlightOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8f, 7.39f)
                lineToRelative(2f, 3f)
                verticalLineTo(20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-9.6f)
                lineToRelative(2f, -3.01f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.39f)
                close()
                moveToRelative(4f, 5.11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(8f, 4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                verticalLineToRelative(6f)
                lineToRelative(2f, 3f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(8f)
                verticalLineTo(11f)
                lineToRelative(2f, -3f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 5.39f)
                lineToRelative(-2f, 3.01f)
                verticalLineTo(20f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-9.61f)
                lineToRelative(-2f, -3f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(0.39f)
                close()
                moveTo(16f, 5f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _FlashlightOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOn: ImageVector? = null
