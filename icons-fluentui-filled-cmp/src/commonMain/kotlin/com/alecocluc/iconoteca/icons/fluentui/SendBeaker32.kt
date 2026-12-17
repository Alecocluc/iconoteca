package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendBeaker32: ImageVector
    get() {
        if (_SendBeaker32 != null) {
            return _SendBeaker32!!
        }
        _SendBeaker32 = ImageVector.Builder(
            name = "SendBeaker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.17f, 1.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                lineToRelative(2.86f, 8.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0.79f, 0.68f)
                lineToRelative(11.87f, 1.98f)
                curveToRelative(0.56f, 0.09f, 0.56f, 0.89f, 0f, 0.98f)
                lineTo(5.72f, 17.47f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, 0.68f)
                lineToRelative(-2.85f, 8.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.8f)
                lineToRelative(16.32f, -8.16f)
                verticalLineToRelative(-0.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.5f, -4.95f)
                horizontalLineToRelative(8f)
                curveToRelative(0.3f, 0f, 0.59f, 0.05f, 0.85f, 0.15f)
                curveToRelative(0.33f, -0.7f, 0.1f, -1.6f, -0.68f, -2f)
                lineToRelative(-25f, -12.49f)
                close()
                moveTo(20f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.66f)
                arcToRelative(3f, 3f, 0f, false, false, 0.44f, 1.56f)
                lineToRelative(0.47f, 0.78f)
                horizontalLineToRelative(-7.82f)
                lineToRelative(0.47f, -0.78f)
                arcToRelative(3f, 3f, 0f, false, false, 0.44f, -1.56f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0.18f, 9.5f)
                lineToRelative(-0.89f, 1.46f)
                arcTo(2f, 2f, 0f, false, false, 21f, 32f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.7f, -3.04f)
                lineToRelative(-0.88f, -1.46f)
                horizontalLineToRelative(-9.64f)
                close()
            }
        }.build()
        return _SendBeaker32!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker32: ImageVector? = null
