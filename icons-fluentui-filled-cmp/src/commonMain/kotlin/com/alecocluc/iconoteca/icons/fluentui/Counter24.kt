package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Counter24: ImageVector
    get() {
        if (_Counter24 != null) {
            return _Counter24!!
        }
        _Counter24 = ImageVector.Builder(
            name = "Counter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.55f, 4f)
                curveToRelative(-0.03f, 0.16f, -0.05f, 0.33f, -0.05f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.16f, -0.02f, -0.32f, -0.04f, -0.47f)
                arcTo(3f, 3f, 0f, false, true, 22f, 7f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -2.85f, 3f)
                horizontalLineToRelative(-0.65f)
                verticalLineToRelative(-6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.35f, -0.44f)
                lineToRelative(-0.02f, 0.01f)
                verticalLineToRelative(0.02f)
                lineToRelative(-0.05f, 0.05f)
                arcToRelative(1.96f, 1.96f, 0f, false, true, -1.01f, 0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.36f, 1.46f)
                curveToRelative(0.2f, -0.05f, 0.4f, -0.12f, 0.57f, -0.2f)
                verticalLineTo(20f)
                horizontalLineToRelative(-4.25f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.8f)
                close()
                moveTo(7f, 9.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(11.25f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-6.4f)
                arcTo(3f, 3f, 0f, false, true, 2f, 17f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6.25f)
                close()
                moveTo(7f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 8f)
                close()
                moveToRelative(10.87f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.13f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.13f, -0.5f)
                horizontalLineToRelative(1.74f)
                close()
            }
        }.build()
        return _Counter24!!
    }

@Suppress("ObjectPropertyName")
private var _Counter24: ImageVector? = null
