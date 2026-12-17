package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Food48: ImageVector
    get() {
        if (_Food48 != null) {
            return _Food48!!
        }
        _Food48 = ImageVector.Builder(
            name = "Food48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.61f, 4f)
                curveToRelative(-0.64f, 0f, -1.26f, 0.46f, -1.36f, 1.18f)
                curveTo(9.1f, 6.12f, 8f, 13.67f, 8f, 17f)
                curveToRelative(0f, 2.2f, 0.95f, 4.17f, 2.45f, 5.54f)
                curveToRelative(0.7f, 0.64f, 1.05f, 1.28f, 1.05f, 1.85f)
                verticalLineToRelative(0.12f)
                curveToRelative(-0.1f, 1.17f, -1f, 12.47f, -1f, 14.49f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                arcToRelative(461.83f, 461.83f, 0f, false, false, -1f, -14.61f)
                curveToRelative(0f, -0.57f, 0.36f, -1.21f, 1.05f, -1.85f)
                arcTo(7.48f, 7.48f, 0f, false, false, 23f, 17f)
                curveToRelative(0f, -3.33f, -1.1f, -10.88f, -1.25f, -11.82f)
                arcTo(1.38f, 1.38f, 0f, false, false, 20.4f, 4f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.8f, 0f, -1.37f, 0.65f, -1.37f, 1.37f)
                verticalLineToRelative(10.51f)
                arcToRelative(1.12f, 1.12f, 0f, true, true, -2.24f, 0f)
                verticalLineTo(5.32f)
                arcToRelative(1.26f, 1.26f, 0f, true, false, -2.52f, 0.05f)
                verticalLineToRelative(10.51f)
                arcToRelative(1.12f, 1.12f, 0f, true, true, -2.24f, 0f)
                verticalLineTo(5.37f)
                curveTo(12f, 4.65f, 11.43f, 4f, 10.63f, 4f)
                horizontalLineToRelative(-0.02f)
                close()
                moveToRelative(20.3f, 20f)
                lineToRelative(-0.06f, 0.91f)
                lineToRelative(-0.35f, 5.1f)
                curveToRelative(-0.25f, 3.78f, -0.5f, 7.9f, -0.5f, 8.99f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                curveToRelative(0f, -1.2f, -0.32f, -5.8f, -0.59f, -9.75f)
                verticalLineToRelative(-0.13f)
                curveToRelative(-0.22f, -3.17f, -0.41f, -5.88f, -0.41f, -6.37f)
                verticalLineTo(5.25f)
                curveTo(39f, 4.56f, 38.44f, 4f, 37.75f, 4f)
                horizontalLineToRelative(-0.5f)
                arcTo(11.25f, 11.25f, 0f, false, false, 26f, 15.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(1.66f)
                close()
            }
        }.build()
        return _Food48!!
    }

@Suppress("ObjectPropertyName")
private var _Food48: ImageVector? = null
