package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp32: ImageVector
    get() {
        if (_ApprovalsApp32 != null) {
            return _ApprovalsApp32!!
        }
        _ApprovalsApp32 = ImageVector.Builder(
            name = "ApprovalsApp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.87f, 2.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(4f, 4f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-4f, 4f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(1.86f, -1.87f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 9.69f, 10.75f)
                curveToRelative(0.09f, -0.69f, 0.64f, -1.25f, 1.33f, -1.25f)
                curveToRelative(0.69f, 0f, 1.26f, 0.56f, 1.19f, 1.25f)
                arcTo(12f, 12f, 0f, true, true, 15.74f, 6f)
                lineToRelative(-1.87f, -1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveToRelative(7.26f, 13.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-4.62f, 4.61f)
                lineToRelative(-1.62f, -1.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(5.5f, -5.5f)
                close()
            }
        }.build()
        return _ApprovalsApp32!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp32: ImageVector? = null
