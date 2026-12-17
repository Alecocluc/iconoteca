package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenStart48: ImageVector
    get() {
        if (_ShareScreenStart48 != null) {
            return _ShareScreenStart48!!
        }
        _ShareScreenStart48 = ImageVector.Builder(
            name = "ShareScreenStart48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 14.75f)
                curveToRelative(0.33f, 0f, 0.65f, 0.13f, 0.88f, 0.37f)
                lineToRelative(6f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-3.87f, -3.86f)
                verticalLineToRelative(12.73f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(19.02f)
                lineToRelative(-3.87f, 3.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(6f, -6f)
                curveToRelative(0.23f, -0.24f, 0.55f, -0.37f, 0.88f, -0.37f)
                close()
                moveTo(8.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 38.1f, 5.9f, 40f, 8.25f, 40f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 40f, 44f, 38.1f, 44f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(44f, 9.9f, 42.1f, 8f, 39.75f, 8f)
                horizontalLineTo(8.25f)
                close()
                moveTo(6.5f, 12.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _ShareScreenStart48!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart48: ImageVector? = null
