package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ApprovalsApp32: ImageVector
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
                moveTo(14.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(2.27f, -2.28f)
                lineTo(16f, 8f)
                arcToRelative(10f, 10f, 0f, true, false, 9.95f, 11f)
                curveToRelative(0.06f, -0.55f, 0.5f, -1f, 1.05f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 0.96f, 1f)
                arcTo(12f, 12f, 0f, true, true, 16.6f, 6.01f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(6.4f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(1.8f, 1.79f)
                lineToRelative(4.8f, -4.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp32!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp32: ImageVector? = null
