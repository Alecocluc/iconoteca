package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SaveAs: ImageVector
    get() {
        if (_SaveAs != null) {
            return _SaveAs!!
        }
        _SaveAs = ImageVector.Builder(
            name = "SaveAs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.4f)
                verticalLineTo(7f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(9.4f)
                lineToRelative(8.6f, -8.6f)
                close()
                moveTo(15f, 15f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                close()
                moveTo(6f, 6f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(13.99f, 10.25f)
                lineToRelative(1.77f, 1.77f)
                lineTo(16.77f, 23f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.77f)
                lineToRelative(4.99f, -4.98f)
                close()
                moveToRelative(3.62f, -0.09f)
                lineToRelative(-1.2f, 1.2f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(1.2f, -1.2f)
                lineToRelative(1.77f, 1.77f)
                close()
            }
        }.build()
        return _SaveAs!!
    }

@Suppress("ObjectPropertyName")
private var _SaveAs: ImageVector? = null
