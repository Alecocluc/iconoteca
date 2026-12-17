package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLine24: ImageVector
    get() {
        if (_ColorLine24 != null) {
            return _ColorLine24!!
        }
        _ColorLine24 = ImageVector.Builder(
            name = "ColorLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.38f, 14f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 16.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 22f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-5.95f)
                lineToRelative(-1.32f, 1.31f)
                lineToRelative(-0.2f, 0.19f)
                horizontalLineToRelative(7.47f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.37f, 0.2f, -0.7f, 0.5f, -0.87f)
                arcToRelative(2f, 2f, 0f, false, true, 0.1f, -0.74f)
                lineToRelative(0.28f, -0.89f)
                close()
                moveTo(18.65f, 2.94f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 0f, 4.56f)
                lineToRelative(-7.13f, 7.1f)
                curveToRelative(-0.26f, 0.27f, -0.58f, 0.46f, -0.94f, 0.57f)
                lineToRelative(-4.3f, 1.29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.23f, -1.27f)
                lineToRelative(1.36f, -4.22f)
                curveToRelative(0.1f, -0.35f, 0.3f, -0.65f, 0.55f, -0.9f)
                lineToRelative(7.13f, -7.13f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 4.56f, 0f)
                close()
                moveTo(15.15f, 4f)
                lineToRelative(-7.13f, 7.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.18f, 0.3f)
                lineToRelative(-1.07f, 3.33f)
                lineToRelative(3.38f, -1.02f)
                curveToRelative(0.12f, -0.03f, 0.23f, -0.1f, 0.31f, -0.19f)
                lineToRelative(7.13f, -7.1f)
                arcTo(1.72f, 1.72f, 0f, true, false, 15.15f, 4f)
                close()
            }
        }.build()
        return _ColorLine24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLine24: ImageVector? = null
