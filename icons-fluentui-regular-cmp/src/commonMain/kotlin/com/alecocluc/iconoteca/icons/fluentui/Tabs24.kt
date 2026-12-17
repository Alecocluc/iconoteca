package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tabs24: ImageVector
    get() {
        if (_Tabs24 != null) {
            return _Tabs24!!
        }
        _Tabs24 = ImageVector.Builder(
            name = "Tabs24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 9.25f)
                curveTo(2f, 5.25f, 5.25f, 2f, 9.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.35f, 0f, 2.51f, 0.83f, 3f, 2f)
                horizontalLineToRelative(-1.78f)
                curveToRelative(-0.31f, -0.3f, -0.74f, -0.5f, -1.22f, -0.5f)
                horizontalLineToRelative(-3.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 3.5f, 9.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.48f, 0.2f, 0.9f, 0.5f, 1.22f)
                verticalLineToRelative(1.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2f, -3f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(3f, 1f)
                curveTo(5f, 7.35f, 7.35f, 5f, 10.25f, 5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.35f, 0f, 2.51f, 0.83f, 3f, 2f)
                horizontalLineToRelative(-1.78f)
                curveToRelative(-0.31f, -0.3f, -0.74f, -0.5f, -1.22f, -0.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.48f, 0.2f, 0.9f, 0.5f, 1.22f)
                verticalLineToRelative(1.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2f, -3f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(11.25f, 8f)
                arcTo(3.25f, 3.25f, 0f, false, false, 8f, 11.25f)
                verticalLineToRelative(7.5f)
                curveTo(8f, 20.55f, 9.46f, 22f, 11.25f, 22f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                curveTo(22f, 9.45f, 20.54f, 8f, 18.75f, 8f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(9.5f, 11.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Tabs24!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs24: ImageVector? = null
