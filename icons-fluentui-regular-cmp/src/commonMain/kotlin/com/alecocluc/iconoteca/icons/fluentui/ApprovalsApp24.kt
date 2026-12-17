package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp24: ImageVector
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
                moveTo(11.78f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(11.94f, 4f)
                arcToRelative(9f, 9f, 0f, true, false, 9.02f, 9.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, -0.13f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -7.52f, -8.19f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(4f, 8.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.47f, 1.47f)
                lineToRelative(3.97f, -3.97f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp24!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp24: ImageVector? = null
