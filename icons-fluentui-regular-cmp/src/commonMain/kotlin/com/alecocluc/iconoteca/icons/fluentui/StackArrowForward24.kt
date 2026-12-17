package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackArrowForward24: ImageVector
    get() {
        if (_StackArrowForward24 != null) {
            return _StackArrowForward24!!
        }
        _StackArrowForward24 = ImageVector.Builder(
            name = "StackArrowForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
                moveToRelative(1.85f, -8.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineToRelative(-2.04f)
                arcTo(3.25f, 3.25f, 0f, false, false, 14f, 8.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveTo(15f, 7.01f, 16f, 6f, 17.25f, 6f)
                horizontalLineToRelative(2.04f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveTo(17f, 13f)
                verticalLineToRelative(-0.02f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1.5f, -0.3f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7.08f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveToRelative(1f, -0.02f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 1.5f, -0.3f)
                verticalLineToRelative(0.82f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-9f)
                arcTo(2f, 2f, 0f, false, true, 4.56f, 16f)
                horizontalLineTo(15.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-0.52f)
                close()
                moveToRelative(4f, -1.79f)
                curveToRelative(-0.44f, 0.43f, -0.95f, 0.8f, -1.5f, 1.08f)
                verticalLineToRelative(1.98f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineTo(7.06f)
                arcTo(2f, 2f, 0f, false, false, 9f, 20f)
                horizontalLineToRelative(7.25f)
                arcTo(5.75f, 5.75f, 0f, false, false, 22f, 14.25f)
                verticalLineToRelative(-3.06f)
                close()
            }
        }.build()
        return _StackArrowForward24!!
    }

@Suppress("ObjectPropertyName")
private var _StackArrowForward24: ImageVector? = null
