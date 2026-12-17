package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp16: ImageVector
    get() {
        if (_ApprovalsApp16 != null) {
            return _ApprovalsApp16!!
        }
        _ApprovalsApp16 = ImageVector.Builder(
            name = "ApprovalsApp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.85f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(8.3f, 2f)
                arcTo(6.5f, 6.5f, 0f, true, false, 15f, 8.5f)
                verticalLineToRelative(-0.04f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.48f, -0.46f)
                horizontalLineToRelative(-0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0.5f)
                arcTo(5.5f, 5.5f, 0f, true, true, 8.29f, 3f)
                lineTo(7.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(4f, 6f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8.5f, 8.79f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp16!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp16: ImageVector? = null
