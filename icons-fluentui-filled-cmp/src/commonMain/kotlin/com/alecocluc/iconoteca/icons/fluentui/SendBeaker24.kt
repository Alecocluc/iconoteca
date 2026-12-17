package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendBeaker24: ImageVector
    get() {
        if (_SendBeaker24 != null) {
            return _SendBeaker24!!
        }
        _SendBeaker24 = ImageVector.Builder(
            name = "SendBeaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.81f, 11.95f)
                lineToRelative(-7.53f, 1.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.31f)
                lineToRelative(-2.6f, 6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 0.94f)
                lineToRelative(11.97f, -5.98f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.45f, -3.44f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.15f, 0f, 0.3f, 0.02f, 0.44f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.36f, -0.97f)
                lineToRelative(-18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.94f)
                lineToRelative(2.6f, 6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.32f)
                lineToRelative(7.53f, 1.26f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.39f)
                close()
                moveToRelative(2.94f, 2.55f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(2.7f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, 0.99f)
                lineToRelative(-0.47f, 0.81f)
                horizontalLineToRelative(5.46f)
                lineToRelative(-0.47f, -0.81f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, -1f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(15.2f, 20f)
                lineToRelative(-1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.5f, 24f)
                horizontalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.24f)
                lineToRelative(-1f, -1.76f)
                horizontalLineToRelative(-6.6f)
                close()
            }
        }.build()
        return _SendBeaker24!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker24: ImageVector? = null
