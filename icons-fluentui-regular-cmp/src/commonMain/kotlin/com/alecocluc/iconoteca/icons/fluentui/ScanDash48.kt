package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanDash48: ImageVector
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
                moveTo(10.25f, 6.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveTo(4f, 6.8f, 6.8f, 4f, 10.25f, 4f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(0f, 35f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(5.5f)
                curveTo(4f, 41.2f, 6.8f, 44f, 10.25f, 44f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(41.5f, 10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(5.5f)
                curveTo(41.2f, 4f, 44f, 6.8f, 44f, 10.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(37.75f, 41.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(5.5f)
                curveTo(44f, 41.2f, 41.2f, 44f, 37.75f, 44f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-25f, -17.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(20f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(14f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _ScanDash48!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDash48: ImageVector? = null
