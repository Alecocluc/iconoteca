package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint16: ImageVector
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
                moveTo(11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                close()
                moveTo(3f, 11.5f)
                verticalLineToRelative(-7f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.47f)
                lineTo(9f, 6.2f)
                verticalLineToRelative(3.62f)
                lineToRelative(-2.34f, -0.78f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 9.5f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                close()
                moveToRelative(10f, 0f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.8f)
                lineToRelative(2.34f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, -0.47f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, -0.47f)
                lineTo(7f, 5.8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                close()
            }
        }.build()
        return _SquareDovetailJoint16!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint16: ImageVector? = null
