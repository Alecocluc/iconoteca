package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Lyrics: ImageVector
    get() {
        if (_Lyrics != null) {
            return _Lyrics!!
        }
        _Lyrics = ImageVector.Builder(
            name = "Lyrics",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(14f)
                lineToRelative(2f, -2f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4.03f)
                curveToRelative(-0.62f, -0.83f, -1f, -1.85f, -1f, -2.97f)
                reflectiveCurveToRelative(0.38f, -2.14f, 1f, -2.97f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, 10f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3f, -3f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 11.97f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                lineToRelative(-2f, 2f)
                verticalLineTo(4f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2.03f)
                curveToRelative(0.52f, -0.69f, 1.2f, -1.25f, 2f, -1.6f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2.42f)
                arcToRelative(5.16f, 5.16f, 0f, false, true, -2f, -1.61f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(14f, -2.82f)
                curveToRelative(-0.31f, -0.11f, -0.65f, -0.18f, -1f, -0.18f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5.18f)
                close()
            }
        }.build()
        return _Lyrics!!
    }

@Suppress("ObjectPropertyName")
private var _Lyrics: ImageVector? = null
