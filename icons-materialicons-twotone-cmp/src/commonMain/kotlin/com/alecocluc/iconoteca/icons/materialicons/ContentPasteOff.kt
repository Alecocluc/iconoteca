package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ContentPasteOff: ImageVector
    get() {
        if (_ContentPasteOff != null) {
            return _ContentPasteOff!!
        }
        _ContentPasteOff = ImageVector.Builder(
            name = "ContentPasteOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10.83f, 8f)
                horizontalLineTo(17f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(11.17f)
                lineTo(10.83f, 8f)
                close()
                moveTo(5f, 19f)
                verticalLineTo(7.83f)
                lineTo(16.17f, 19f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3f, 5.83f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(5f, 19f)
                verticalLineTo(7.83f)
                lineTo(16.17f, 19f)
                horizontalLineTo(5f)
                close()
                moveTo(17f, 8f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(11.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(5.83f)
                lineToRelative(5f, 5f)
                horizontalLineTo(17f)
                close()
                moveToRelative(-5f, -5f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _ContentPasteOff!!
    }

@Suppress("ObjectPropertyName")
private var _ContentPasteOff: ImageVector? = null
