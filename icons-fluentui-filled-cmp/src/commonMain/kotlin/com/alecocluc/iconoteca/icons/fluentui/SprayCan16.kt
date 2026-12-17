package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SprayCan16: ImageVector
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
                moveTo(14f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(14f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(-3.01f, 0.94f)
                curveToRelative(0f, -0.03f, 0f, -0.05f, -0.02f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.12f, -0.22f)
                lineTo(9f, 4.29f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.8f)
                lineTo(4.15f, 6.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.29f)
                verticalLineToRelative(0.02f)
                lineTo(4f, 6.5f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.47f)
                lineToRelative(-0.01f, -0.03f)
                close()
                moveTo(7f, 3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                close()
                moveToRelative(-0.3f, 2f)
                horizontalLineToRelative(1.6f)
                lineToRelative(1f, 1f)
                horizontalLineTo(5.7f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _SprayCan16!!
    }

@Suppress("ObjectPropertyName")
private var _SprayCan16: ImageVector? = null
