package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TabletMac: ImageVector
    get() {
        if (_TabletMac != null) {
            return _TabletMac!!
        }
        _TabletMac = ImageVector.Builder(
            name = "TabletMac",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 3f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 0f)
                horizontalLineToRelative(-14f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 2.5f)
                verticalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 24f)
                horizontalLineToRelative(14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 0f)
                close()
                moveToRelative(-7f, 23f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(7.5f, -4f)
                horizontalLineTo(4f)
                verticalLineTo(3f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _TabletMac!!
    }

@Suppress("ObjectPropertyName")
private var _TabletMac: ImageVector? = null
