package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagLock16: ImageVector
    get() {
        if (_TagLock16 != null) {
            return _TagLock16!!
        }
        _TagLock16 = ImageVector.Builder(
            name = "TagLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.54f, 6.33f)
                lineTo(6.3f, 1.6f)
                curveToRelative(0.37f, -0.37f, 0.88f, -0.58f, 1.41f, -0.59f)
                lineTo(10.97f, 1f)
                arcTo(2f, 2f, 0f, false, true, 13f, 3.01f)
                lineToRelative(-0.02f, 2.38f)
                arcTo(3f, 3f, 0f, false, false, 8.5f, 8f)
                verticalLineToRelative(0.06f)
                arcTo(2f, 2f, 0f, false, false, 7f, 10f)
                verticalLineToRelative(2.9f)
                curveToRelative(-0.72f, 0.27f, -1.57f, 0.12f, -2.15f, -0.46f)
                lineTo(1.54f, 9.16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                close()
                moveToRelative(7.72f, -1.67f)
                curveToRelative(0.3f, 0.3f, 0.8f, 0.3f, 1.1f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(9.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _TagLock16!!
    }

@Suppress("ObjectPropertyName")
private var _TagLock16: ImageVector? = null
