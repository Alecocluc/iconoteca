package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint48: ImageVector
    get() {
        if (_SquareDovetailJoint48 != null) {
            return _SquareDovetailJoint48!!
        }
        _SquareDovetailJoint48 = ImageVector.Builder(
            name = "SquareDovetailJoint48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                close()
                moveTo(8.5f, 35.75f)
                verticalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineTo(18f)
                verticalLineToRelative(10.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.63f, 1.2f)
                lineToRelative(7.87f, -2.53f)
                verticalLineToRelative(11.8f)
                lineToRelative(-7.87f, -2.52f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.63f, 1.2f)
                verticalLineTo(39.5f)
                horizontalLineToRelative(-5.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                close()
                moveToRelative(31f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineTo(20.5f)
                verticalLineToRelative(-9.22f)
                lineToRelative(7.87f, 2.52f)
                arcTo(1.25f, 1.25f, 0f, false, false, 30f, 31.61f)
                verticalLineTo(16.4f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.63f, -1.2f)
                lineToRelative(-7.87f, 2.53f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(23.5f)
                close()
            }
        }.build()
        return _SquareDovetailJoint48!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint48: ImageVector? = null
