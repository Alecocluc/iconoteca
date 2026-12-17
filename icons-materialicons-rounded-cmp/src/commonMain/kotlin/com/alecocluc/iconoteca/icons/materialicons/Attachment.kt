package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Attachment: ImageVector
    get() {
        if (_Attachment != null) {
            return _Attachment!!
        }
        _Attachment = ImageVector.Builder(
            name = "Attachment",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 16f)
                horizontalLineTo(7.17f)
                curveToRelative(-2.09f, 0f, -3.95f, -1.53f, -4.15f, -3.61f)
                arcTo(3.998f, 3.998f, 0f, false, true, 7f, 8f)
                horizontalLineToRelative(12.36f)
                curveToRelative(1.31f, 0f, 2.5f, 0.94f, 2.63f, 2.24f)
                arcTo(2.5f, 2.5f, 0f, false, true, 19.5f, 13f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineTo(9.14f)
                curveToRelative(-1.31f, 0f, -2.5f, 0.94f, -2.63f, 2.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 14.5f)
                horizontalLineToRelative(10.33f)
                curveToRelative(2.09f, 0f, 3.95f, -1.53f, 4.15f, -3.61f)
                arcTo(3.993f, 3.993f, 0f, false, false, 19.5f, 6.5f)
                horizontalLineTo(7.23f)
                curveToRelative(-2.87f, 0f, -5.44f, 2.1f, -5.71f, 4.96f)
                arcTo(5.505f, 5.505f, 0f, false, false, 7f, 17.5f)
                horizontalLineToRelative(10.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Attachment!!
    }

@Suppress("ObjectPropertyName")
private var _Attachment: ImageVector? = null
