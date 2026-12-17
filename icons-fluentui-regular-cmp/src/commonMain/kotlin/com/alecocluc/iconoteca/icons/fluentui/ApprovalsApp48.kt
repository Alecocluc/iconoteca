package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp48: ImageVector
    get() {
        if (_ApprovalsApp48 != null) {
            return _ApprovalsApp48!!
        }
        _ApprovalsApp48 = ImageVector.Builder(
            name = "ApprovalsApp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.62f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(5.25f, 5.25f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-5.25f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(3.33f, -3.34f)
                arcToRelative(15.5f, 15.5f, 0f, true, false, 14.5f, 16.72f)
                curveToRelative(0.06f, -0.69f, 0.61f, -1.25f, 1.3f, -1.25f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.2f, 1.25f)
                arcTo(18f, 18f, 0f, true, true, 24.5f, 8.01f)
                lineToRelative(-2.87f, -2.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveToRelative(11.26f, 18.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-8.62f, 8.61f)
                lineToRelative(-3.37f, -3.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.25f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 0f)
                lineToRelative(9.5f, -9.5f)
                close()
            }
        }.build()
        return _ApprovalsApp48!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp48: ImageVector? = null
