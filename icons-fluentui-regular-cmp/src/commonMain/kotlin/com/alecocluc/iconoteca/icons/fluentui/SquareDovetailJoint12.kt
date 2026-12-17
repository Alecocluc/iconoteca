package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint12: ImageVector
    get() {
        if (_SquareDovetailJoint12 != null) {
            return _SquareDovetailJoint12!!
        }
        _SquareDovetailJoint12 = ImageVector.Builder(
            name = "SquareDovetailJoint12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(3f, 8f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.62f, 0.49f)
                lineTo(7f, 5.14f)
                verticalLineToRelative(1.72f)
                lineToRelative(-1.38f, -0.34f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 7f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                verticalLineTo(7.64f)
                lineTo(7.38f, 8f)
                curveToRelative(0.15f, 0.03f, 0.3f, 0f, 0.43f, -0.1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 7.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, -0.49f)
                lineTo(6f, 4.36f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _SquareDovetailJoint12!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint12: ImageVector? = null
