package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RawOff: ImageVector
    get() {
        if (_RawOff != null) {
            return _RawOff!!
        }
        _RawOff = ImageVector.Builder(
            name = "RawOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.15f, 14.32f)
                lineToRelative(0.59f, -2.36f)
                lineToRelative(0.76f, 3.04f)
                horizontalLineToRelative(1.48f)
                lineToRelative(1.5f, -6f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-0.74f, 3f)
                lineToRelative(-0.74f, -3f)
                horizontalLineToRelative(-1.52f)
                lineToRelative(-0.74f, 3f)
                lineToRelative(-0.74f, -3f)
                horizontalLineTo(14f)
                lineToRelative(0.72f, 2.9f)
                close()
                moveTo(1.39f, 4.22f)
                lineTo(6.17f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.9f, 2f)
                horizontalLineTo(8f)
                lineToRelative(-0.9f, -2.1f)
                curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f)
                verticalLineToRelative(-0.67f)
                lineToRelative(1.43f, 1.43f)
                lineTo(8.75f, 15f)
                horizontalLineToRelative(1.5f)
                lineToRelative(0.38f, -1.5f)
                horizontalLineToRelative(0.04f)
                lineToRelative(9.11f, 9.11f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveTo(6.5f, 11.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _RawOff!!
    }

@Suppress("ObjectPropertyName")
private var _RawOff: ImageVector? = null
