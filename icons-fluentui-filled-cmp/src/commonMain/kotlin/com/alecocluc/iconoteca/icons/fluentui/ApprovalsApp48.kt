package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp48: ImageVector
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
                moveTo(21.44f, 3.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineTo(23.88f, 11f)
                arcToRelative(15f, 15f, 0f, true, false, 15.05f, 16.5f)
                curveToRelative(0.08f, -0.83f, 0.74f, -1.5f, 1.57f, -1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.44f, 1.5f)
                arcTo(18f, 18f, 0f, true, true, 23.88f, 8f)
                lineToRelative(-2.44f, -2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                close()
                moveToRelative(11.12f, 19.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-7.94f, 7.94f)
                lineToRelative(-2.94f, -2.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineToRelative(4f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(9f, -9f)
                close()
            }
        }.build()
        return _ApprovalsApp48!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp48: ImageVector? = null
