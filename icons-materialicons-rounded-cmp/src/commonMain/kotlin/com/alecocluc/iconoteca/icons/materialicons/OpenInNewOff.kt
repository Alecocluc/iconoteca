package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.OpenInNewOff: ImageVector
    get() {
        if (_OpenInNewOff != null) {
            return _OpenInNewOff!!
        }
        _OpenInNewOff = ImageVector.Builder(
            name = "OpenInNewOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.79f, 5.8f)
                lineToRelative(-1.94f, -1.94f)
                arcToRelative(0.506f, 0.506f, 0f, false, true, 0.36f, -0.86f)
                horizontalLineToRelative(5.29f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5.29f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineTo(18.21f, 7.2f)
                lineToRelative(-4.09f, 4.09f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.08f, -4.08f)
                close()
                moveTo(19f, 13f)
                verticalLineToRelative(3.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(13f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(0.07f, 8.9f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.83f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                close()
                moveToRelative(-2.9f, -2.9f)
                lineToRelative(-4.88f, -4.88f)
                lineToRelative(-0.88f, 0.88f)
                arcTo(0.996f, 0.996f, 0f, true, true, 9f, 13.59f)
                lineToRelative(0.88f, -0.88f)
                lineTo(5f, 7.83f)
                verticalLineTo(19f)
                horizontalLineToRelative(11.17f)
                close()
                moveTo(7.83f, 5f)
                horizontalLineTo(11f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(5.83f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _OpenInNewOff!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNewOff: ImageVector? = null
