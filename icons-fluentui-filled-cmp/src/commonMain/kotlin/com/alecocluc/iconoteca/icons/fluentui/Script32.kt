package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Script32: ImageVector
    get() {
        if (_Script32 != null) {
            return _Script32!!
        }
        _Script32 = ImageVector.Builder(
            name = "Script32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 2f)
                arcToRelative(4.21f, 4.21f, 0f, false, true, 1f, 0.14f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -2.96f, 3.46f)
                lineToRelative(-0.04f, 0.29f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, 0f, 0.03f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(15f)
                close()
                moveTo(16f, 24f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.13f, 0.4f, 2.16f, 1.03f, 3f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(13f)
                close()
                moveTo(28f, 4f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.1f, -1f, 0.28f)
                curveToRelative(-0.6f, 0.34f, -1f, 0.98f, -1f, 1.72f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _Script32!!
    }

@Suppress("ObjectPropertyName")
private var _Script32: ImageVector? = null
