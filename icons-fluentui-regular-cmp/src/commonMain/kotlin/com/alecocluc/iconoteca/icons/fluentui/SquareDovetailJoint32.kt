package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint32: ImageVector
    get() {
        if (_SquareDovetailJoint32 != null) {
            return _SquareDovetailJoint32!!
        }
        _SquareDovetailJoint32 = ImageVector.Builder(
            name = "SquareDovetailJoint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                close()
                moveTo(5f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineTo(11f)
                verticalLineToRelative(7.73f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, 0.96f)
                lineTo(19f, 11.86f)
                verticalLineToRelative(8.29f)
                lineToRelative(-6.74f, -1.84f)
                arcToRelative(1f, 1f, 0f, false, false, -1.26f, 0.96f)
                verticalLineTo(27f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                close()
                moveToRelative(22f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-6.42f)
                lineToRelative(6.74f, 1.84f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, -0.97f)
                verticalLineToRelative(-10.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.26f, -0.97f)
                lineTo(13f, 11.42f)
                verticalLineTo(5f)
                horizontalLineToRelative(11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(17f)
                close()
            }
        }.build()
        return _SquareDovetailJoint32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint32: ImageVector? = null
