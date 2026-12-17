package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwimmingPool24: ImageVector
    get() {
        if (_SwimmingPool24 != null) {
            return _SwimmingPool24!!
        }
        _SwimmingPool24 = ImageVector.Builder(
            name = "SwimmingPool24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(6.03f)
                curveToRelative(0.63f, 0.06f, 1.3f, 0.19f, 2f, 0.41f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3.48f)
                curveToRelative(0.8f, 0f, 1.48f, -0.17f, 2f, -0.35f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-6f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(0.6f, 9.02f)
                curveToRelative(-1.03f, 0.13f, -1.7f, 0.55f, -2f, 0.77f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, -1.6f)
                curveToRelative(0.49f, -0.37f, 1.49f, -0.97f, 2.95f, -1.15f)
                arcToRelative(8.87f, 8.87f, 0f, false, true, 5.51f, 1.32f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.63f, 0.18f)
                arcToRelative(1f, 1f, 0f, false, true, 1.02f, 1.72f)
                arcToRelative(9.49f, 9.49f, 0f, false, true, -9.64f, -0.17f)
                curveTo(9.03f, 15.05f, 7.6f, 14.9f, 6.6f, 15.02f)
                close()
                moveToRelative(-2f, 4.77f)
                curveToRelative(0.3f, -0.22f, 0.97f, -0.64f, 2f, -0.77f)
                curveToRelative(1f, -0.12f, 2.43f, 0.03f, 4.27f, 1.07f)
                arcToRelative(9.49f, 9.49f, 0f, false, false, 9.64f, 0.17f)
                arcToRelative(1f, 1f, 0f, true, false, -1.02f, -1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.63f, -0.18f)
                arcToRelative(8.87f, 8.87f, 0f, false, false, -5.51f, -1.32f)
                arcToRelative(6.14f, 6.14f, 0f, false, false, -2.96f, 1.16f)
                arcToRelative(1f, 1f, 0f, false, false, 1.22f, 1.6f)
                close()
            }
        }.build()
        return _SwimmingPool24!!
    }

@Suppress("ObjectPropertyName")
private var _SwimmingPool24: ImageVector? = null
