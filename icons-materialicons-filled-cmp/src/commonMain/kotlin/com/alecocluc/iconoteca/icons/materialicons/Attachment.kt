package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Attachment: ImageVector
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
                moveTo(2f, 12.5f)
                curveTo(2f, 9.46f, 4.46f, 7f, 7.5f, 7f)
                horizontalLineTo(18f)
                curveToRelative(2.21f, 0f, 4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineTo(9.41f)
                curveToRelative(-0.55f, 0f, -0.55f, 1f, 0f, 1f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                horizontalLineTo(7.5f)
                curveTo(5.57f, 9f, 4f, 10.57f, 4f, 12.5f)
                reflectiveCurveTo(5.57f, 16f, 7.5f, 16f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineTo(7.5f)
                curveTo(4.46f, 18f, 2f, 15.54f, 2f, 12.5f)
                close()
            }
        }.build()
        return _Attachment!!
    }

@Suppress("ObjectPropertyName")
private var _Attachment: ImageVector? = null
