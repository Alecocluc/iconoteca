package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareDovetailJoint28: ImageVector
    get() {
        if (_SquareDovetailJoint28 != null) {
            return _SquareDovetailJoint28!!
        }
        _SquareDovetailJoint28 = ImageVector.Builder(
            name = "SquareDovetailJoint28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 16.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, -0.73f)
                lineToRelative(5.54f, 1.6f)
                verticalLineToRelative(-7.33f)
                lineToRelative(-5.54f, 1.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, -0.72f)
                verticalLineTo(3f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(10f)
                verticalLineToRelative(-8.2f)
                close()
                moveTo(21.25f, 3f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(7.2f)
                lineToRelative(5.54f, -1.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, 0.72f)
                verticalLineToRelative(9.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, 0.72f)
                lineToRelative(-5.54f, -1.59f)
                verticalLineTo(25f)
                horizontalLineToRelative(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                close()
            }
        }.build()
        return _SquareDovetailJoint28!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint28: ImageVector? = null
