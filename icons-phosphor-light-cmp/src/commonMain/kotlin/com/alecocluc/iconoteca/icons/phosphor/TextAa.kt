package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextAa: ImageVector
    get() {
        if (_TextAa != null) {
            return _TextAa!!
        }
        _TextAa = ImageVector.Builder(
            name = "TextAa",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(85.43f, 53.45f)
                arcToRelative(6f, 6f, 0f, false, false, -10.86f, 0f)
                lineToRelative(-64f, 136f)
                arcToRelative(6f, 6f, 0f, true, false, 10.86f, 5.11f)
                lineTo(38.63f, 158f)
                horizontalLineToRelative(82.74f)
                lineToRelative(17.2f, 36.55f)
                arcToRelative(6f, 6f, 0f, true, false, 10.86f, -5.11f)
                close()
                moveTo(44.28f, 146f)
                lineTo(80f, 70.09f)
                lineTo(115.72f, 146f)
                close()
                moveTo(200f, 98f)
                curveToRelative(-12.21f, 0f, -21.71f, 3.28f, -28.23f, 9.74f)
                arcToRelative(6f, 6f, 0f, false, false, 8.46f, 8.52f)
                curveToRelative(4.18f, -4.15f, 10.84f, -6.26f, 19.77f, -6.26f)
                curveToRelative(14.34f, 0f, 26f, 9.87f, 26f, 22f)
                verticalLineToRelative(7.24f)
                arcTo(40.36f, 40.36f, 0f, false, false, 200f, 130f)
                curveToRelative(-20.95f, 0f, -38f, 15.25f, -38f, 34f)
                reflectiveCurveToRelative(17.05f, 34f, 38f, 34f)
                arcToRelative(40.36f, 40.36f, 0f, false, false, 26f, -9.24f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(132f)
                curveTo(238f, 113.25f, 221f, 98f, 200f, 98f)
                close()
                moveToRelative(0f, 88f)
                curveToRelative(-14.34f, 0f, -26f, -9.87f, -26f, -22f)
                reflectiveCurveToRelative(11.66f, -22f, 26f, -22f)
                reflectiveCurveToRelative(26f, 9.87f, 26f, 22f)
                reflectiveCurveTo(214.34f, 186f, 200f, 186f)
                close()
            }
        }.build()
        return _TextAa!!
    }

@Suppress("ObjectPropertyName")
private var _TextAa: ImageVector? = null
