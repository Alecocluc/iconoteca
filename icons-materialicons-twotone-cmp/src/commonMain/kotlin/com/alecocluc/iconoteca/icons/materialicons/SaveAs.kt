package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SaveAs: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(16.17f, 5f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(9.4f)
                lineToRelative(4.6f, -4.6f)
                verticalLineTo(7.83f)
                lineTo(16.17f, 5f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
                moveToRelative(3f, -8f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.4f)
                verticalLineTo(7f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(7.4f)
                lineToRelative(2f, -2f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(11.17f)
                lineTo(19f, 7.83f)
                verticalLineToRelative(6.57f)
                lineToRelative(2f, -2f)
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
                moveToRelative(3.26f, 0.26f)
                lineToRelative(-0.85f, 0.85f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(0.85f, -0.85f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                lineToRelative(1.06f, 1.06f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                close()
            }
        }.build()
        return _SaveAs!!
    }

@Suppress("ObjectPropertyName")
private var _SaveAs: ImageVector? = null
