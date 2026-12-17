package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp28: ImageVector
    get() {
        if (_ApprovalsApp28 != null) {
            return _ApprovalsApp28!!
        }
        _ApprovalsApp28 = ImageVector.Builder(
            name = "ApprovalsApp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.7f, 1.7f)
                arcToRelative(10.51f, 10.51f, 0f, true, false, 10.59f, 10.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, -0.04f)
                arcToRelative(9.01f, 9.01f, 0f, true, true, -9.06f, -9.24f)
                lineToRelative(-1.73f, 1.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(5f, 10f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-5.25f, 5.25f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.72f, 1.72f)
                lineToRelative(4.72f, -4.72f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp28!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp28: ImageVector? = null
