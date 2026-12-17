package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowDownOff28: ImageVector
    get() {
        if (_DesktopArrowDownOff28 != null) {
            return _DesktopArrowDownOff28!!
        }
        _DesktopArrowDownOff28 = ImageVector.Builder(
            name = "DesktopArrowDownOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.94f, 21f)
                lineToRelative(4.78f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.4f, 0.4f)
                curveTo(2.25f, 4.1f, 2f, 4.65f, 2f, 5.26f)
                verticalLineToRelative(13.5f)
                curveTo(2f, 20f, 3f, 21f, 4.25f, 21f)
                horizontalLineTo(10f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(8.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(11.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                horizontalLineTo(18f)
                verticalLineTo(21f)
                horizontalLineToRelative(1.94f)
                close()
                moveTo(26f, 18.75f)
                curveToRelative(0f, 1.1f, -0.8f, 2.03f, -1.85f, 2.22f)
                lineToRelative(-6.55f, -6.55f)
                arcTo(7.48f, 7.48f, 0f, false, false, 26f, 12.6f)
                verticalLineToRelative(6.15f)
                close()
                moveTo(6.18f, 3f)
                lineToRelative(7.4f, 7.4f)
                arcTo(7.48f, 7.48f, 0f, false, true, 14.5f, 3f)
                horizontalLineTo(6.18f)
                close()
                moveTo(27f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(21f, 10.29f)
                verticalLineTo(3.5f)
                close()
                moveTo(16.5f, 21f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(21f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff28!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff28: ImageVector? = null
