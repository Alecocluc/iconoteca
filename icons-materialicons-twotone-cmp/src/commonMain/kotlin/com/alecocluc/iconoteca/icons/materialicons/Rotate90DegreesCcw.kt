package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Rotate90DegreesCcw: ImageVector
    get() {
        if (_Rotate90DegreesCcw != null) {
            return _Rotate90DegreesCcw!!
        }
        _Rotate90DegreesCcw = ImageVector.Builder(
            name = "Rotate90DegreesCcw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.35f, 9.24f)
                lineTo(3.69f, 12.9f)
                lineToRelative(3.65f, 3.66f)
                lineTo(11f, 12.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.34f, 6.41f)
                lineTo(0.86f, 12.9f)
                lineToRelative(6.49f, 6.48f)
                lineToRelative(6.49f, -6.48f)
                lineToRelative(-6.5f, -6.49f)
                close()
                moveToRelative(0f, 10.15f)
                lineTo(3.69f, 12.9f)
                lineToRelative(3.66f, -3.66f)
                lineTo(11f, 12.9f)
                lineToRelative(-3.66f, 3.66f)
                close()
                moveToRelative(12.02f, -9.92f)
                arcTo(8.95f, 8.95f, 0f, false, false, 13f, 4f)
                verticalLineTo(0.76f)
                lineTo(8.76f, 5f)
                lineTo(13f, 9.24f)
                verticalLineTo(6f)
                curveToRelative(1.79f, 0f, 3.58f, 0.68f, 4.95f, 2.05f)
                arcToRelative(7.007f, 7.007f, 0f, false, true, 0f, 9.9f)
                arcToRelative(6.973f, 6.973f, 0f, false, true, -7.79f, 1.44f)
                lineToRelative(-1.49f, 1.49f)
                curveTo(10.02f, 21.62f, 11.51f, 22f, 13f, 22f)
                curveToRelative(2.3f, 0f, 4.61f, -0.88f, 6.36f, -2.64f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 0f, -12.72f)
                close()
            }
        }.build()
        return _Rotate90DegreesCcw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCcw: ImageVector? = null
