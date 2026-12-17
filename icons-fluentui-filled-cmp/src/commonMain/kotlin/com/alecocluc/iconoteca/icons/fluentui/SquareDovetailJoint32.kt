package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareDovetailJoint32: ImageVector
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
                moveTo(11f, 19.27f)
                arcToRelative(1f, 1f, 0f, false, true, 1.26f, -0.96f)
                lineTo(19f, 20.14f)
                verticalLineToRelative(-8.29f)
                lineToRelative(-6.74f, 1.84f)
                arcToRelative(1f, 1f, 0f, false, true, -1.26f, -0.96f)
                verticalLineTo(3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineTo(11f)
                verticalLineToRelative(-9.73f)
                close()
                moveTo(24.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(8.42f)
                lineToRelative(6.74f, -1.84f)
                arcToRelative(1f, 1f, 0f, false, true, 1.26f, 0.96f)
                verticalLineToRelative(10.91f)
                arcToRelative(1f, 1f, 0f, false, true, -1.26f, 0.97f)
                lineTo(13f, 20.58f)
                verticalLineTo(29f)
                horizontalLineToRelative(11.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                close()
            }
        }.build()
        return _SquareDovetailJoint32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint32: ImageVector? = null
