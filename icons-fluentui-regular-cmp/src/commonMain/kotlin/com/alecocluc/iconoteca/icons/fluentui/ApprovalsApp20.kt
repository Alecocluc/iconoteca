package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp20: ImageVector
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
                moveTo(9.85f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(10.29f, 3f)
                horizontalLineTo(9.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 7.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcTo(6.5f, 6.5f, 0f, true, true, 9.5f, 4f)
                horizontalLineToRelative(0.8f)
                lineTo(9.14f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(3.5f, 5.99f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0.01f, 0.7f)
                lineToRelative(-3.85f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, 0f)
                lineToRelative(-1.65f, -1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.72f, -0.7f)
                lineToRelative(1.29f, 1.34f)
                lineToRelative(3.49f, -3.63f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, -0.01f)
                close()
            }
        }.build()
        return _ApprovalsApp20!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp20: ImageVector? = null
