package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LunchDining: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 18f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(8f, -13f)
                curveToRelative(-3.39f, 0f, -6.99f, 0.81f, -7.82f, 3f)
                horizontalLineToRelative(15.66f)
                curveToRelative(-0.13f, -0.37f, -0.35f, -0.7f, -0.66f, -1.01f)
                curveTo(17.93f, 5.73f, 15.31f, 5f, 12f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(2f, -1f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(14.66f, -6.5f)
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
                moveTo(4.18f, 8f)
                curveTo(5.01f, 5.81f, 8.61f, 5f, 12f, 5f)
                curveToRelative(3.31f, 0f, 5.93f, 0.73f, 7.19f, 1.99f)
                curveToRelative(0.3f, 0.31f, 0.52f, 0.64f, 0.65f, 1.01f)
                horizontalLineTo(4.18f)
                close()
            }
        }.build()
        return _LunchDining!!
    }

@Suppress("ObjectPropertyName")
private var _LunchDining: ImageVector? = null
