package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanObject20: ImageVector
    get() {
        if (_ScanObject20 != null) {
            return _ScanObject20!!
        }
        _ScanObject20 = ImageVector.Builder(
            name = "ScanObject20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(17f, 4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 4.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveTo(15.5f, 17f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveTo(8.77f, 6.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.46f, 0f)
                lineToRelative(2.6f, 3.75f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.58f, 13f)
                horizontalLineTo(7.41f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.23f, -2.35f)
                lineTo(8.77f, 6.9f)
                close()
                moveToRelative(1.64f, 0.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.82f, 0f)
                lineToRelative(-2.6f, 3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.42f, 0.78f)
                horizontalLineToRelative(5.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, -0.78f)
                lineToRelative(-2.59f, -3.75f)
                close()
            }
        }.build()
        return _ScanObject20!!
    }

@Suppress("ObjectPropertyName")
private var _ScanObject20: ImageVector? = null
