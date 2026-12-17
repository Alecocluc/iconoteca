package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp16: ImageVector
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
                moveTo(8.31f, 0.26f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.12f, 0.98f)
                lineToRelative(0.68f, 0.79f)
                arcTo(6.5f, 6.5f, 0f, true, false, 15f, 8.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.25f)
                arcToRelative(5f, 5f, 0f, true, true, -5.7f, -4.95f)
                lineToRelative(-0.61f, 0.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, 1f)
                lineToRelative(1.75f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1f)
                lineToRelative(-1.75f, -2f)
                close()
                moveToRelative(3.5f, 5.99f)
                curveToRelative(0.27f, 0.3f, 0.25f, 0.78f, -0.06f, 1.05f)
                lineTo(9f, 9.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.03f, -0.02f)
                lineTo(6.72f, 8.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.74f, 0.74f)
                lineToRelative(2.23f, -2.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, 0.05f)
                close()
            }
        }.build()
        return _ApprovalsApp16!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp16: ImageVector? = null
