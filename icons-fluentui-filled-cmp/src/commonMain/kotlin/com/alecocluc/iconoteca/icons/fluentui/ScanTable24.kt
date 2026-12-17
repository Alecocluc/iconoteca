package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanTable24: ImageVector
    get() {
        if (_ScanTable24 != null) {
            return _ScanTable24!!
        }
        _ScanTable24 = ImageVector.Builder(
            name = "ScanTable24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0f, 13.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                close()
                moveTo(18.75f, 3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                curveTo(22f, 3.45f, 20.54f, 2f, 18.75f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1.75f, 15.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                close()
                moveTo(18f, 11f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -2.82f, 3f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(11f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-3f, -5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.82f)
                verticalLineTo(9.5f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _ScanTable24!!
    }

@Suppress("ObjectPropertyName")
private var _ScanTable24: ImageVector? = null
