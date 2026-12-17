package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareDovetailJoint20: ImageVector
    get() {
        if (_SquareDovetailJoint20 != null) {
            return _SquareDovetailJoint20!!
        }
        _SquareDovetailJoint20 = ImageVector.Builder(
            name = "SquareDovetailJoint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.47f)
                lineTo(12f, 12.53f)
                verticalLineTo(7.47f)
                lineTo(8.67f, 8.7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 8.23f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5.25f)
                close()
                moveTo(14f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.51f)
                lineToRelative(3.33f, -1.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, 0.47f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.68f, 0.47f)
                lineTo(9f, 12.47f)
                verticalLineTo(17f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _SquareDovetailJoint20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint20: ImageVector? = null
