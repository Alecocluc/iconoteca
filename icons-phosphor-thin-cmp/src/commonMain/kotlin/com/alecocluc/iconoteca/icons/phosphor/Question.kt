package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Question: ImageVector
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
                moveTo(136f, 180f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 180f)
                close()
                moveTo(128f, 76f)
                curveToRelative(-19.85f, 0f, -36f, 14.36f, -36f, 32f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -13.23f, 12.56f, -24f, 28f, -24f)
                reflectiveCurveToRelative(28f, 10.77f, 28f, 24f)
                reflectiveCurveToRelative(-12.56f, 24f, -28f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-4.2f)
                curveToRelative(18f, -1.77f, 32f, -15.36f, 32f, -31.8f)
                curveTo(164f, 90.36f, 147.85f, 76f, 128f, 76f)
                close()
                moveToRelative(100f, 52f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _Question!!
    }

@Suppress("ObjectPropertyName")
private var _Question: ImageVector? = null
