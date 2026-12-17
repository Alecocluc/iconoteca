package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenPersonP28: ImageVector
    get() {
        if (_ShareScreenPersonP28 != null) {
            return _ShareScreenPersonP28!!
        }
        _ShareScreenPersonP28 = ImageVector.Builder(
            name = "ShareScreenPersonP28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                arcToRelative(0.26f, 0.26f, 0f, false, true, -0.26f, -0.25f)
                arcTo(4f, 4f, 0f, true, false, 18.85f, 20f)
                horizontalLineToRelative(-0.8f)
                arcTo(3.04f, 3.04f, 0f, false, false, 15f, 23.04f)
                verticalLineToRelative(0.21f)
                curveToRelative(0f, 0.25f, 0.02f, 0.5f, 0.07f, 0.75f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(6f, 2f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(1.5f, 4.75f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(15f, 2.5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(2.5f, 6.25f)
                curveToRelative(0f, 1.87f, -1.57f, 3.75f, -5.5f, 3.75f)
                curveToRelative(-3.93f, 0f, -5.5f, -1.88f, -5.5f, -3.75f)
                verticalLineToRelative(-0.2f)
                curveToRelative(0f, -1.13f, 0.92f, -2.05f, 2.05f, -2.05f)
                horizontalLineToRelative(6.9f)
                curveToRelative(1.13f, 0f, 2.05f, 0.92f, 2.05f, 2.04f)
                verticalLineToRelative(0.21f)
                close()
            }
        }.build()
        return _ShareScreenPersonP28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonP28: ImageVector? = null
