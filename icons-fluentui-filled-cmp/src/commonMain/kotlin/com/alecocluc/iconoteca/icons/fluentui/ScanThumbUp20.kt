package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanThumbUp20: ImageVector
    get() {
        if (_ScanThumbUp20 != null) {
            return _ScanThumbUp20!!
        }
        _ScanThumbUp20 = ImageVector.Builder(
            name = "ScanThumbUp20",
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
                moveTo(11.15f, 4.55f)
                curveToRelative(-0.83f, -0.23f, -1.43f, 0.38f, -1.63f, 0.85f)
                curveToRelative(-0.15f, 0.36f, -0.28f, 0.61f, -0.45f, 0.94f)
                lineToRelative(-0.37f, 0.71f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -1.04f, 1.43f)
                lineToRelative(-1.24f, 0.7f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, -0.8f, 2.18f)
                lineToRelative(0.35f, 0.9f)
                curveToRelative(0.2f, 0.51f, 0.65f, 0.9f, 1.18f, 1.06f)
                lineToRelative(3.61f, 1.08f)
                arcTo(2.2f, 2.2f, 0f, false, false, 13.5f, 13f)
                lineToRelative(0.92f, -3f)
                curveToRelative(0.36f, -1.17f, -0.56f, -2.3f, -1.77f, -2.3f)
                horizontalLineToRelative(-0.28f)
                curveToRelative(0.08f, -0.34f, 0.14f, -0.74f, 0.14f, -1.1f)
                curveToRelative(-0.01f, -0.34f, -0.04f, -0.76f, -0.23f, -1.15f)
                arcToRelative(1.68f, 1.68f, 0f, false, false, -1.13f, -0.9f)
                close()
            }
        }.build()
        return _ScanThumbUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ScanThumbUp20: ImageVector? = null
