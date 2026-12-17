package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Food20: ImageVector
    get() {
        if (_Food20 != null) {
            return _Food20!!
        }
        _Food20 = ImageVector.Builder(
            name = "Food20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.18f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, 0.38f)
                curveTo(3.99f, 2.52f, 3.5f, 5.6f, 3.5f, 7f)
                arcToRelative(3f, 3f, 0f, false, false, 1.13f, 2.35f)
                curveToRelative(0.25f, 0.2f, 0.37f, 0.41f, 0.37f, 0.6f)
                verticalLineToRelative(0.5f)
                arcToRelative(318.17f, 318.17f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.19f, 0.12f, -0.4f, 0.37f, -0.6f)
                arcTo(3f, 3f, 0f, false, false, 9.5f, 7f)
                curveToRelative(0f, -1.4f, -0.5f, -4.5f, -0.5f, -4.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, -0.4f)
                curveTo(8.58f, 2f, 8.52f, 2f, 8.5f, 2f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.03f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.99f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(11f, 6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 15.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.98f)
                lineToRelative(0.02f, 0.22f)
                arcToRelative(625.58f, 625.58f, 0f, false, true, 0.23f, 2.7f)
                curveToRelative(0.12f, 1.5f, 0.25f, 3.16f, 0.25f, 3.6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                curveToRelative(0f, -0.44f, 0.13f, -2.1f, 0.25f, -3.6f)
                lineToRelative(0.17f, -2.04f)
                lineToRelative(0.03f, -0.36f)
                horizontalLineToRelative(-0.45f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 8.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(8.5f, 2f)
                close()
            }
        }.build()
        return _Food20!!
    }

@Suppress("ObjectPropertyName")
private var _Food20: ImageVector? = null
