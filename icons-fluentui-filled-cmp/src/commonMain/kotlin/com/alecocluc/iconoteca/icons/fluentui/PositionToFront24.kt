package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PositionToFront24: ImageVector
    get() {
        if (_PositionToFront24 != null) {
            return _PositionToFront24!!
        }
        _PositionToFront24 = ImageVector.Builder(
            name = "PositionToFront24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3.75f, 1f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10f, 3.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.02f, -0.75f, 0.07f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(1.32f)
                curveToRelative(-0.05f, 0.24f, -0.07f, 0.5f, -0.07f, 0.75f)
                verticalLineTo(10f)
                horizontalLineTo(3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 1f, 7.25f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(14f, 19f)
                verticalLineToRelative(1.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.75f, 23f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23f, 20.25f)
                verticalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20.25f, 14f)
                horizontalLineTo(19f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.26f, -0.02f, 0.5f, -0.07f, 0.75f)
                horizontalLineToRelative(1.32f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-1.32f)
                curveToRelative(-0.24f, 0.05f, -0.5f, 0.07f, -0.75f, 0.07f)
                horizontalLineTo(14f)
                close()
                moveTo(6f, 9.25f)
                curveTo(6f, 7.45f, 7.46f, 6f, 9.25f, 6f)
                horizontalLineToRelative(5.5f)
                curveTo(16.55f, 6f, 18f, 7.46f, 18f, 9.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 14.75f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _PositionToFront24!!
    }

@Suppress("ObjectPropertyName")
private var _PositionToFront24: ImageVector? = null
