package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterAltOff: ImageVector
    get() {
        if (_FilterAltOff != null) {
            return _FilterAltOff!!
        }
        _FilterAltOff = ImageVector.Builder(
            name = "FilterAltOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.83f, 6f)
                horizontalLineToRelative(8.12f)
                lineToRelative(-3.57f, 4.55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.95f, 6f)
                lineToRelative(-3.57f, 4.55f)
                lineToRelative(1.43f, 1.43f)
                curveToRelative(1.03f, -1.31f, 4.98f, -6.37f, 4.98f, -6.37f)
                arcTo(0.998f, 0.998f, 0f, false, false, 19f, 4f)
                horizontalLineTo(6.83f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(8.12f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(10f, 13f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.17f)
                lineToRelative(5.78f, 5.78f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
            }
        }.build()
        return _FilterAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAltOff: ImageVector? = null
