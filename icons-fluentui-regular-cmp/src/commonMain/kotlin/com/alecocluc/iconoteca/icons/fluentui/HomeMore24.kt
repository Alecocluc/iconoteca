package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMore24: ImageVector
    get() {
        if (_HomeMore24 != null) {
            return _HomeMore24!!
        }
        _HomeMore24 = ImageVector.Builder(
            name = "HomeMore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(4.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(5.5f, 1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(-8.5f, 4f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(4.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(3f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveTo(10.54f, 2.53f)
                curveToRelative(0.83f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.76f, 5.7f)
                curveToRelative(0.5f, 0.43f, 0.8f, 1.06f, 0.8f, 1.72f)
                verticalLineToRelative(9.3f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 21f, 3f, 20.22f, 3f, 19.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.66f, 0.3f, -1.3f, 0.8f, -1.72f)
                lineToRelative(6.74f, -5.7f)
                close()
                moveToRelative(1.93f, 1.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.74f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.57f)
                verticalLineToRelative(9.3f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.27f, -0.57f)
                lineToRelative(-6.76f, -5.7f)
                close()
            }
        }.build()
        return _HomeMore24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMore24: ImageVector? = null
