package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Polyline: ImageVector
    get() {
        if (_Polyline != null) {
            return _Polyline!!
        }
        _Polyline = ImageVector.Builder(
            name = "Polyline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(12f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 16f)
                verticalLineToRelative(1.26f)
                lineToRelative(-6f, -3f)
                verticalLineToRelative(-3.17f)
                lineTo(11.7f, 8f)
                horizontalLineTo(16f)
                verticalLineTo(2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(4.9f)
                lineTo(7.3f, 10f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                lineToRelative(7f, 3.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(12f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(12f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Polyline!!
    }

@Suppress("ObjectPropertyName")
private var _Polyline: ImageVector? = null
