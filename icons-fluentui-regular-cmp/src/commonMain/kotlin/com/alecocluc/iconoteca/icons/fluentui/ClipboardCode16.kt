package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardCode16: ImageVector
    get() {
        if (_ClipboardCode16 != null) {
            return _ClipboardCode16!!
        }
        _ClipboardCode16 = ImageVector.Builder(
            name = "ClipboardCode16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.09f, 2f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(-0.17f, 0f, -0.34f, 0.02f, -0.5f, 0.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.5f, -1.2f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, -1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.09f)
                lineToRelative(-0.03f, 0.09f)
                curveToRelative(-0.09f, 0.31f, -0.07f, 0.63f, 0.03f, 0.91f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(0.59f)
                close()
                moveTo(6.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(2.87f, 12.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.82f, -0.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, -0.35f)
                lineToRelative(2f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.97f, 0.28f)
                lineToRelative(-2f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.2f)
                close()
                moveTo(7.38f, 9.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, -0.65f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.65f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, -0.65f)
                lineToRelative(-1.22f, -1.42f)
                lineToRelative(1.22f, -1.43f)
                close()
                moveToRelative(5.3f, 3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.71f)
                lineToRelative(1.22f, -1.42f)
                lineToRelative(-1.22f, -1.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.76f, -0.65f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.65f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.06f)
                close()
            }
        }.build()
        return _ClipboardCode16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardCode16: ImageVector? = null
