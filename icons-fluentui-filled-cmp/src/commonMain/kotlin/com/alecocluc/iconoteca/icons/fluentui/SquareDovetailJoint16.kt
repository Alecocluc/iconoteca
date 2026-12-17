package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareDovetailJoint16: ImageVector
    get() {
        if (_SquareDovetailJoint16 != null) {
            return _SquareDovetailJoint16!!
        }
        _SquareDovetailJoint16 = ImageVector.Builder(
            name = "SquareDovetailJoint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.47f)
                lineTo(9f, 9.8f)
                verticalLineTo(6.19f)
                lineToRelative(-2.34f, 0.78f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(6f)
                verticalLineTo(9.5f)
                close()
                moveTo(11.5f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.8f)
                lineToRelative(2.34f, -0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.47f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.07f)
                lineTo(7f, 10.2f)
                verticalLineTo(14f)
                horizontalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                close()
            }
        }.build()
        return _SquareDovetailJoint16!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint16: ImageVector? = null
