package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PositionBackward24: ImageVector
    get() {
        if (_PositionBackward24 != null) {
            return _PositionBackward24!!
        }
        _PositionBackward24 = ImageVector.Builder(
            name = "PositionBackward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 6.5f)
                horizontalLineToRelative(-5.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineToRelative(5.75f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-8f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(6.5f)
                close()
                moveTo(22f, 18.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-3.25f, 1.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8f)
                curveTo(9.78f, 9f, 9f, 9.78f, 9f, 10.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _PositionBackward24!!
    }

@Suppress("ObjectPropertyName")
private var _PositionBackward24: ImageVector? = null
