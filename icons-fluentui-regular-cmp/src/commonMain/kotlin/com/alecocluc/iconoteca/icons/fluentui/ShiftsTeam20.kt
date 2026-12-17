package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShiftsTeam20: ImageVector
    get() {
        if (_ShiftsTeam20 != null) {
            return _ShiftsTeam20!!
        }
        _ShiftsTeam20 = ImageVector.Builder(
            name = "ShiftsTeam20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(6.5f)
                close()
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1f, -0.09f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, 0.08f, 1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(3.75f, 14.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveTo(4f, 19f)
                curveToRelative(2.14f, 0f, 3f, -1.1f, 3f, -2.19f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, -1.29f, -1.31f)
                horizontalLineTo(2.3f)
                arcTo(1.3f, 1.3f, 0f, false, false, 1f, 16.81f)
                curveToRelative(0f, 1.1f, 0.86f, 2.19f, 3f, 2.19f)
                close()
                moveToRelative(3.5f, -0.5f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(0.35f, -0.51f, 0.52f, -1.1f, 0.52f, -1.69f)
                curveToRelative(0f, -0.48f, -0.15f, -0.93f, -0.4f, -1.31f)
                horizontalLineToRelative(1.33f)
                curveToRelative(0.6f, 0f, 1.07f, 0.5f, 1.07f, 1.13f)
                curveToRelative(0f, 0.93f, -0.71f, 1.87f, -2.5f, 1.87f)
                close()
                moveToRelative(0.25f, -4f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _ShiftsTeam20!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsTeam20: ImageVector? = null
