package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Question: ImageVector
    get() {
        if (_Question != null) {
            return _Question!!
        }
        _Question = ImageVector.Builder(
            name = "Question",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138f, 180f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 180f)
                close()
                moveTo(128f, 74f)
                curveToRelative(-21f, 0f, -38f, 15.25f, -38f, 34f)
                verticalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -12.13f, 11.66f, -22f, 26f, -22f)
                reflectiveCurveToRelative(26f, 9.87f, 26f, 22f)
                reflectiveCurveToRelative(-11.66f, 22f, -26f, 22f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-2.42f)
                curveToRelative(18.11f, -2.58f, 32f, -16.66f, 32f, -33.58f)
                curveTo(166f, 89.25f, 149f, 74f, 128f, 74f)
                close()
                moveToRelative(102f, 54f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90f, 90f, 0f, true, false, -90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, false, 218f, 128f)
                close()
            }
        }.build()
        return _Question!!
    }

@Suppress("ObjectPropertyName")
private var _Question: ImageVector? = null
