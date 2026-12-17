package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Food16: ImageVector
    get() {
        if (_Food16 != null) {
            return _Food16!!
        }
        _Food16 = ImageVector.Builder(
            name = "Food16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.72f, 1.05f)
                curveToRelative(0.15f, 0.08f, 0.24f, 0.2f, 0.27f, 0.34f)
                curveToRelative(0.02f, 0.08f, 0.51f, 2.2f, 0.51f, 3.61f)
                arcToRelative(3f, 3f, 0f, false, true, -1.13f, 2.35f)
                curveToRelative(-0.25f, 0.2f, -0.37f, 0.41f, -0.37f, 0.6f)
                verticalLineToRelative(0.55f)
                lineToRelative(0.28f, 2.12f)
                curveToRelative(0.1f, 0.94f, 0.22f, 1.96f, 0.22f, 2.38f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                curveToRelative(0f, -0.42f, 0.11f, -1.44f, 0.22f, -2.38f)
                arcTo(161.35f, 161.35f, 0f, false, true, 3f, 8.43f)
                verticalLineToRelative(-0.48f)
                curveToRelative(0f, -0.19f, -0.12f, -0.4f, -0.37f, -0.6f)
                arcTo(3f, 3f, 0f, false, true, 1.5f, 5f)
                curveToRelative(0f, -1.41f, 0.49f, -3.52f, 0.51f, -3.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.39f)
                curveToRelative(0.27f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.99f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, -0.03f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.27f, 0.23f, -0.5f, 0.5f, -0.5f)
                curveToRelative(0.03f, 0f, 0.13f, 0f, 0.23f, 0.05f)
                close()
                moveTo(9f, 5.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 13.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5.97f)
                lineToRelative(0.02f, 0.18f)
                arcToRelative(262.15f, 262.15f, 0f, false, true, 0.23f, 2.24f)
                curveToRelative(0.12f, 1.26f, 0.25f, 2.66f, 0.25f, 3.11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                curveToRelative(0f, -0.45f, 0.13f, -1.85f, 0.25f, -3.11f)
                lineToRelative(0.17f, -1.7f)
                lineToRelative(0.02f, -0.19f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _Food16!!
    }

@Suppress("ObjectPropertyName")
private var _Food16: ImageVector? = null
