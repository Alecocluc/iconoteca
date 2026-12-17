package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Question: ImageVector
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
                moveTo(144f, 180f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 180f)
                close()
                moveToRelative(92f, -52f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
                moveTo(128f, 64f)
                curveToRelative(-24.26f, 0f, -44f, 17.94f, -44f, 40f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -8.82f, 9f, -16f, 20f, -16f)
                reflectiveCurveToRelative(20f, 7.18f, 20f, 16f)
                reflectiveCurveToRelative(-9f, 16f, -20f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 23.73f, 2.56f)
                curveTo(158.31f, 137.88f, 172f, 122.37f, 172f, 104f)
                curveTo(172f, 81.94f, 152.26f, 64f, 128f, 64f)
                close()
            }
        }.build()
        return _Question!!
    }

@Suppress("ObjectPropertyName")
private var _Question: ImageVector? = null
