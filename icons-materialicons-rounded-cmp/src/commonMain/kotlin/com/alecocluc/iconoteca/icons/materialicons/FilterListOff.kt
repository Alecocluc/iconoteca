package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FilterListOff: ImageVector
    get() {
        if (_FilterListOff != null) {
            return _FilterListOff!!
        }
        _FilterListOff = ImageVector.Builder(
            name = "FilterListOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(8.83f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(-3f, 5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(-4.02f, 4.81f)
                curveToRelative(0.01f, 0.06f, 0.02f, 0.13f, 0.02f, 0.19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.06f, 0f, 0.13f, 0.01f, 0.19f, 0.02f)
                lineTo(10.17f, 13f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(4f)
                arcToRelative(1.003f, 1.003f, 0f, false, true, -0.62f, -1.79f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-5.09f, -5.09f)
                close()
            }
        }.build()
        return _FilterListOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterListOff: ImageVector? = null
