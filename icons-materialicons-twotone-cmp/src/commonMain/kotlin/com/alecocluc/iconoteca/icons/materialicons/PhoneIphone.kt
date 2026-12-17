package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PhoneIphone: ImageVector
    get() {
        if (_PhoneIphone != null) {
            return _PhoneIphone!!
        }
        _PhoneIphone = ImageVector.Builder(
            name = "PhoneIphone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(14f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 1f)
                horizontalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 3.5f)
                verticalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 1f)
                close()
                moveToRelative(-4f, 21f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(4.5f, -4f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _PhoneIphone!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneIphone: ImageVector? = null
