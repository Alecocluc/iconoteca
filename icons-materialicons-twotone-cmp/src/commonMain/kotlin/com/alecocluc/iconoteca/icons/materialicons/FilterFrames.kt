package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterFrames: ImageVector
    get() {
        if (_FilterFrames != null) {
            return _FilterFrames!!
        }
        _FilterFrames = ImageVector.Builder(
            name = "FilterFrames",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 10f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(6f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineToRelative(-4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4.52f)
                lineToRelative(3.52f, -3.5f)
                lineTo(15.52f, 6f)
                horizontalLineTo(20f)
                verticalLineToRelative(14f)
                close()
                moveTo(6f, 18f)
                horizontalLineToRelative(12f)
                verticalLineTo(8f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(2f, -8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(6f)
                horizontalLineTo(8f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _FilterFrames!!
    }

@Suppress("ObjectPropertyName")
private var _FilterFrames: ImageVector? = null
