package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint20: ImageVector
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
                moveTo(14f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveTo(4f, 14f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.67f, 0.47f)
                lineTo(12f, 7.47f)
                verticalLineToRelative(5.06f)
                lineToRelative(-3.32f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, 0.47f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3.53f)
                lineToRelative(3.32f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.68f, -0.47f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, -0.47f)
                lineTo(9f, 7.51f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _SquareDovetailJoint20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint20: ImageVector? = null
