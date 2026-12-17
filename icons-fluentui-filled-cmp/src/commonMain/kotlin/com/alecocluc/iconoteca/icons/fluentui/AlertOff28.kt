package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOff28: ImageVector
    get() {
        if (_AlertOff28 != null) {
            return _AlertOff28!!
        }
        _AlertOff28 = ImageVector.Builder(
            name = "AlertOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.26f, 4.26f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, -0.98f, 3.96f)
                verticalLineToRelative(4.11f)
                lineToRelative(-1.42f, 3.65f)
                lineToRelative(-0.04f, 0.12f)
                arcTo(1.28f, 1.28f, 0f, false, false, 5.27f, 21f)
                horizontalLineToRelative(14.67f)
                lineToRelative(4.78f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(5.06f, 2.94f)
                lineToRelative(15.37f, 15.37f)
                curveToRelative(0.18f, -0.22f, 0.3f, -0.5f, 0.3f, -0.81f)
                lineToRelative(-0.02f, -0.16f)
                curveToRelative(-0.01f, -0.1f, -0.04f, -0.2f, -0.07f, -0.3f)
                lineTo(22.5f, 15.6f)
                verticalLineTo(11.25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -14.16f, -6.1f)
                close()
                moveTo(17.47f, 22f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.94f, 0f)
                horizontalLineToRelative(6.94f)
                close()
            }
        }.build()
        return _AlertOff28!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff28: ImageVector? = null
