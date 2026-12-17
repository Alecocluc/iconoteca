package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskMultipleCheckmark24: ImageVector
    get() {
        if (_DeskMultipleCheckmark24 != null) {
            return _DeskMultipleCheckmark24!!
        }
        _DeskMultipleCheckmark24 = ImageVector.Builder(
            name = "DeskMultipleCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 18.75f)
                curveTo(11f, 19.99f, 10f, 21f, 8.75f, 21f)
                horizontalLineToRelative(-4.5f)
                curveTo(3.01f, 21f, 2f, 20f, 2f, 18.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(6.75f)
                close()
                moveToRelative(8.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.27f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 1.5f, -0.3f)
                verticalLineToRelative(7.57f)
                close()
                moveToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.04f)
                verticalLineToRelative(-5.53f)
                arcTo(6.51f, 6.51f, 0f, false, false, 22f, 11.2f)
                verticalLineToRelative(6.56f)
                close()
                moveTo(5.25f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(17.5f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-6.48f, 6f)
                curveToRelative(0.1f, 1.32f, 0.6f, 2.52f, 1.36f, 3.5f)
                horizontalLineTo(2f)
                verticalLineTo(9.25f)
                curveTo(2f, 8.01f, 3f, 7f, 4.25f, 7f)
                horizontalLineToRelative(6.77f)
                close()
                moveToRelative(9.83f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(16.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-9.54f, 0.35f)
                curveToRelative(-0.15f, 0.48f, -0.25f, 0.98f, -0.29f, 1.5f)
                horizontalLineToRelative(-6.4f)
                curveToRelative(0.32f, -0.87f, 1.15f, -1.5f, 2.13f, -1.5f)
                horizontalLineToRelative(4.56f)
                close()
            }
        }.build()
        return _DeskMultipleCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultipleCheckmark24: ImageVector? = null
