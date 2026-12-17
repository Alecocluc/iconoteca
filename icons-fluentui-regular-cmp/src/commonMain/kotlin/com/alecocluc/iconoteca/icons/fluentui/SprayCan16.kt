package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SprayCan16: ImageVector
    get() {
        if (_SprayCan16 != null) {
            return _SprayCan16!!
        }
        _SprayCan16 = ImageVector.Builder(
            name = "SprayCan16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(11f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(-3.03f, 0.87f)
                lineToRelative(0.02f, 0.07f)
                verticalLineToRelative(0.02f)
                lineToRelative(0.01f, 0.04f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3.5f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineTo(6.46f)
                lineToRelative(0.01f, -0.02f)
                lineToRelative(0.02f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.12f, -0.22f)
                lineTo(5f, 4.29f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.8f)
                lineToRelative(1.85f, 1.85f)
                curveToRelative(0.06f, 0.06f, 0.1f, 0.14f, 0.13f, 0.22f)
                close()
                moveTo(7f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                close()
                moveToRelative(0.3f, 2f)
                horizontalLineTo(5.7f)
                lineToRelative(-1f, 1f)
                horizontalLineToRelative(3.6f)
                lineToRelative(-1f, -1f)
                close()
                moveToRelative(0.95f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _SprayCan16!!
    }

@Suppress("ObjectPropertyName")
private var _SprayCan16: ImageVector? = null
