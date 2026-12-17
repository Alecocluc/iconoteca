package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagLock16: ImageVector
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
                moveTo(9.27f, 4.66f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.09f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(1.54f, 6.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.3f, 3.29f)
                curveToRelative(0.59f, 0.58f, 1.44f, 0.73f, 2.16f, 0.45f)
                verticalLineToRelative(-1.18f)
                lineToRelative(-0.02f, 0.02f)
                curveToRelative(-0.4f, 0.4f, -1.03f, 0.4f, -1.42f, 0f)
                lineTo(2.25f, 8.45f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineTo(7f, 2.3f)
                curveToRelative(0.18f, -0.19f, 0.44f, -0.3f, 0.7f, -0.3f)
                lineTo(10.98f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.01f, 1f)
                lineToRelative(-0.02f, 2.04f)
                curveToRelative(0.37f, 0.05f, 0.7f, 0.18f, 1f, 0.35f)
                lineTo(13f, 3.02f)
                arcTo(2f, 2f, 0f, false, false, 10.97f, 1f)
                lineToRelative(-3.26f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(1.54f, 6.33f)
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
