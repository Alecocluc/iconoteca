package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LunchDining: ImageVector
    get() {
        if (_LunchDining != null) {
            return _LunchDining!!
        }
        _LunchDining = ImageVector.Builder(
            name = "LunchDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(5f)
                horizontalLineTo(2f)
                close()
                moveToRelative(16.66f, -4.5f)
                curveToRelative(-1.95f, 0f, -2.09f, 1f, -3.33f, 1f)
                curveToRelative(-1.19f, 0f, -1.42f, -1f, -3.33f, -1f)
                curveToRelative(-1.95f, 0f, -2.09f, 1f, -3.33f, 1f)
                curveToRelative(-1.19f, 0f, -1.42f, -1f, -3.33f, -1f)
                curveToRelative(-1.95f, 0f, -2.09f, 1f, -3.33f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(1.9f, 0f, 2.17f, -1f, 3.35f, -1f)
                curveToRelative(1.19f, 0f, 1.42f, 1f, 3.33f, 1f)
                curveToRelative(1.95f, 0f, 2.09f, -1f, 3.33f, -1f)
                curveToRelative(1.19f, 0f, 1.42f, 1f, 3.33f, 1f)
                curveToRelative(1.95f, 0f, 2.09f, -1f, 3.33f, -1f)
                curveToRelative(1.19f, 0f, 1.4f, 0.98f, 3.32f, 1f)
                lineToRelative(-0.01f, -1.98f)
                curveToRelative(-1.61f, -0.33f, -1.62f, -1.02f, -3.33f, -1.02f)
                close()
                moveTo(22f, 9f)
                curveToRelative(0.02f, -4f, -4.28f, -6f, -10f, -6f)
                curveTo(6.29f, 3f, 2f, 5f, 2f, 9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(20f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _LunchDining!!
    }

@Suppress("ObjectPropertyName")
private var _LunchDining: ImageVector? = null
