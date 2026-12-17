package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardMultiple16: ImageVector
    get() {
        if (_ClipboardMultiple16 != null) {
            return _ClipboardMultiple16!!
        }
        _ClipboardMultiple16 = ImageVector.Builder(
            name = "ClipboardMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 1f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.42f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 2f, 3f, 2.67f, 3f, 3.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-0.59f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(6f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 3f)
                horizontalLineToRelative(0.58f)
                curveToRelative(0.21f, 0.58f, 0.77f, 1f, 1.42f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(8.5f, 8.5f)
                verticalLineTo(3.27f)
                arcTo(2f, 2f, 0f, false, true, 14f, 5f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                horizontalLineToRelative(6.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
        }.build()
        return _ClipboardMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardMultiple16: ImageVector? = null
