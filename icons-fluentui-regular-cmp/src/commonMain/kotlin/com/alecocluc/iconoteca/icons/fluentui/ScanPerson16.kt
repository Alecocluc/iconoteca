package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanPerson16: ImageVector
    get() {
        if (_ScanPerson16 != null) {
            return _ScanPerson16!!
        }
        _ScanPerson16 = ImageVector.Builder(
            name = "ScanPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.5f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(1.16f, 10.46f)
                curveToRelative(0.11f, 0.03f, 0.22f, 0.04f, 0.34f, 0.04f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 12.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.16f, 1.46f)
                close()
                moveTo(12.5f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(0.34f, 11.96f)
                curveToRelative(-0.11f, 0.03f, -0.22f, 0.04f, -0.34f, 0.04f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.16f, 1.46f)
                close()
                moveTo(3.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(7.25f, -6.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                close()
                moveToRelative(-4.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
            }
        }.build()
        return _ScanPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _ScanPerson16: ImageVector? = null
