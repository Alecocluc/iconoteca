package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanDash48: ImageVector
    get() {
        if (_ScanDash48 != null) {
            return _ScanDash48!!
        }
        _ScanDash48 = ImageVector.Builder(
            name = "ScanDash48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 7f)
                arcTo(3.25f, 3.25f, 0f, false, false, 7f, 10.25f)
                verticalLineToRelative(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-5.25f)
                curveTo(4f, 6.8f, 6.8f, 4f, 10.25f, 4f)
                horizontalLineToRelative(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-5.25f)
                close()
                moveToRelative(0f, 34f)
                arcTo(3.25f, 3.25f, 0f, false, true, 7f, 37.75f)
                verticalLineTo(32.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(5.25f)
                curveTo(4f, 41.2f, 6.8f, 44f, 10.25f, 44f)
                horizontalLineToRelative(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-5.25f)
                close()
                moveTo(41f, 10.25f)
                curveTo(41f, 8.45f, 39.54f, 7f, 37.75f, 7f)
                horizontalLineTo(32.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(5.25f)
                curveTo(41.2f, 4f, 44f, 6.8f, 44f, 10.25f)
                verticalLineToRelative(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-5.25f)
                close()
                moveTo(37.75f, 41f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(32.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(5.25f)
                curveTo(44f, 41.2f, 41.2f, 44f, 37.75f, 44f)
                horizontalLineTo(32.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(5.25f)
                close()
                moveTo(13f, 24f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-19f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13f, 24f)
                close()
            }
        }.build()
        return _ScanDash48!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDash48: ImageVector? = null
