package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp24: ImageVector
    get() {
        if (_ApprovalsApp24 != null) {
            return _ApprovalsApp24!!
        }
        _ApprovalsApp24 = ImageVector.Builder(
            name = "ApprovalsApp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.54f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.4f)
                lineToRelative(0.76f, -0.77f)
                arcToRelative(7f, 7f, 0f, true, false, 7.65f, 7.85f)
                arcToRelative(1f, 1f, 0f, true, true, 1.98f, 0.24f)
                arcToRelative(9f, 9f, 0f, true, true, -9.57f, -10.1f)
                lineToRelative(-0.82f, -0.81f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(5.67f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineTo(11f, 13.58f)
                lineToRelative(3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp24!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp24: ImageVector? = null
