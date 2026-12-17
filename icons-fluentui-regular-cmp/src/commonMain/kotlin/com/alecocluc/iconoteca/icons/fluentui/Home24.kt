package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Home24: ImageVector
    get() {
        if (_Home24 != null) {
            return _Home24!!
        }
        _Home24 = ImageVector.Builder(
            name = "Home24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.55f, 2.53f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.5f, 0.42f, 0.8f, 1.05f, 0.8f, 1.71f)
                verticalLineToRelative(9.31f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3.5f)
                curveTo(3.78f, 21f, 3f, 20.22f, 3f, 19.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.67f, 0.3f, -1.3f, 0.8f, -1.73f)
                lineToRelative(6.75f, -5.69f)
                close()
                moveToRelative(1.93f, 1.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.75f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.56f)
                verticalLineToRelative(9.31f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.1f, 0.25f, -0.25f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.1f, 0.25f, -0.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.23f, -0.1f, -0.44f, -0.27f, -0.58f)
                lineToRelative(-6.75f, -5.7f)
                close()
            }
        }.build()
        return _Home24!!
    }

@Suppress("ObjectPropertyName")
private var _Home24: ImageVector? = null
