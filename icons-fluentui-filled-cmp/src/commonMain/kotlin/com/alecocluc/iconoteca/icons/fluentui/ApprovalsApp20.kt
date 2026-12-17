package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp20: ImageVector
    get() {
        if (_ApprovalsApp20 != null) {
            return _ApprovalsApp20!!
        }
        _ApprovalsApp20 = ImageVector.Builder(
            name = "ApprovalsApp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.78f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(9.94f, 3f)
                horizontalLineTo(9.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 7.5f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -6.06f, -6f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.25f, -2.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(9.78f, 0.72f)
                close()
                moveToRelative(3.74f, 6.24f)
                curveToRelative(0.3f, 0.29f, 0.3f, 0.76f, 0.02f, 1.06f)
                lineToRelative(-3.85f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 0f)
                lineToRelative(-1.65f, -1.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.08f, -1.04f)
                lineToRelative(1.11f, 1.15f)
                lineToRelative(3.31f, -3.44f)
                curveToRelative(0.29f, -0.3f, 0.76f, -0.3f, 1.06f, -0.02f)
                close()
            }
        }.build()
        return _ApprovalsApp20!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp20: ImageVector? = null
