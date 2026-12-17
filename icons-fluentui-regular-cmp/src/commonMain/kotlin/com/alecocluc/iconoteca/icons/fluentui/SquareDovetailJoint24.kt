package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareDovetailJoint24: ImageVector
    get() {
        if (_SquareDovetailJoint24 != null) {
            return _SquareDovetailJoint24!!
        }
        _SquareDovetailJoint24 = ImageVector.Builder(
            name = "SquareDovetailJoint24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.55f, 3f, 17.75f, 3f)
                close()
                moveTo(4.5f, 17.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(9f)
                verticalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.99f, 0.71f)
                lineTo(13.5f, 9.3f)
                verticalLineToRelative(5.42f)
                lineTo(10f, 13.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.99f, 0.7f)
                verticalLineToRelative(5.26f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveToRelative(15f, 0f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(-4.2f)
                lineToRelative(3.51f, 1.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -0.7f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -0.72f)
                lineTo(10.5f, 8.71f)
                verticalLineToRelative(-4.2f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.74f)
                verticalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _SquareDovetailJoint24!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDovetailJoint24: ImageVector? = null
