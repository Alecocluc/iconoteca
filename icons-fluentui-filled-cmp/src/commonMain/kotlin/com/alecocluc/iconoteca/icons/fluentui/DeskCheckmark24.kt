package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskCheckmark24: ImageVector
    get() {
        if (_DeskCheckmark24 != null) {
            return _DeskCheckmark24!!
        }
        _DeskCheckmark24 = ImageVector.Builder(
            name = "DeskCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.73f, 9.5f)
                lineToRelative(0.27f, 0.46f)
                verticalLineToRelative(7.29f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.25f, 20f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(9.73f)
                close()
                moveTo(22f, 19.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.98f)
                arcToRelative(6.51f, 6.51f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(8.06f)
                close()
                moveTo(5.75f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(17.5f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(3.35f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(16.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(11.5f, 4f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -0.32f, 4f)
                horizontalLineTo(2f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(7.25f)
                close()
            }
        }.build()
        return _DeskCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _DeskCheckmark24: ImageVector? = null
