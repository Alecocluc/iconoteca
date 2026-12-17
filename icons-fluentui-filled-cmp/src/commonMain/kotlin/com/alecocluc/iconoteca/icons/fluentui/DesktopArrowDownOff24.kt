package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowDownOff24: ImageVector
    get() {
        if (_DesktopArrowDownOff24 != null) {
            return _DesktopArrowDownOff24!!
        }
        _DesktopArrowDownOff24 = ImageVector.Builder(
            name = "DesktopArrowDownOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.94f, 18f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.4f, 0.4f)
                curveTo(2.25f, 4.1f, 2f, 4.65f, 2f, 5.26f)
                verticalLineToRelative(10.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.26f, 18f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.49f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(1.44f)
                close()
                moveTo(22f, 15.75f)
                curveToRelative(0f, 0.83f, -0.45f, 1.56f, -1.12f, 1.95f)
                lineTo(16f, 12.83f)
                arcTo(6.52f, 6.52f, 0f, false, false, 22f, 11.19f)
                verticalLineToRelative(4.56f)
                close()
                moveTo(11f, 6.5f)
                curveToRelative(0f, 0.51f, 0.06f, 1.01f, 0.17f, 1.49f)
                lineTo(6.18f, 3f)
                horizontalLineToRelative(5.84f)
                arcTo(6.47f, 6.47f, 0f, false, false, 11f, 6.5f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(18f, 8.29f)
                verticalLineTo(3.5f)
                close()
                moveTo(14f, 18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(18f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff24: ImageVector? = null
