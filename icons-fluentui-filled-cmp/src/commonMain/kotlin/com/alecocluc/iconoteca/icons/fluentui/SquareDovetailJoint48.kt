package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareDovetailJoint48: ImageVector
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
                moveTo(18f, 28.57f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.63f, -1.2f)
                lineToRelative(7.87f, 2.53f)
                verticalLineTo(18.1f)
                lineToRelative(-7.87f, 2.52f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.63f, -1.2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-5.75f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineTo(18f)
                verticalLineTo(28.57f)
                close()
                moveTo(35.75f, 6f)
                horizontalLineTo(20.5f)
                verticalLineToRelative(11.72f)
                lineToRelative(7.87f, -2.52f)
                arcTo(1.25f, 1.25f, 0f, false, true, 30f, 16.39f)
                verticalLineTo(31.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.63f, 1.2f)
                lineToRelative(-7.87f, -2.53f)
                verticalLineTo(42f)
                horizontalLineToRelative(15.25f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                close()
            }
        }.build()
        return _SquareDovetailJoint48!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint48: ImageVector? = null
